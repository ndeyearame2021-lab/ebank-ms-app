package org.example.ebankbot.telegram;

import jakarta.annotation.PostConstruct;
import org.example.ebankbot.agents.EbankAIAgent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.content.Media;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnExpression;
import org.springframework.core.io.FileSystemResource;
import org.springframework.stereotype.Component;
import org.springframework.util.MimeTypeUtils;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.meta.api.methods.ActionType;
import org.telegram.telegrambots.meta.api.methods.GetFile;
import org.telegram.telegrambots.meta.api.methods.send.SendChatAction;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.File;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.api.objects.PhotoSize;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;

import java.util.List;

// Le bot Telegram ne démarre que si telegram.bot.token est renseigné
@Component
@ConditionalOnExpression("!'${telegram.bot.token:}'.isBlank()")
public class TelegramBot extends TelegramLongPollingBot {
    private static final Logger log = LoggerFactory.getLogger(TelegramBot.class);
    private static final int MAX_MESSAGE_LENGTH = 4096;
    private EbankAIAgent ebankAIAgent;

    public TelegramBot(@Value("${telegram.bot.token}") String token, EbankAIAgent ebankAIAgent) {
        super(token);
        this.ebankAIAgent = ebankAIAgent;
    }

    // Au démarrage, le bot s'abonne à Telegram pour recevoir les messages
    @PostConstruct
    public void registerBot() throws TelegramApiException {
        new TelegramBotsApi(DefaultBotSession.class).registerBot(this);
    }

    // Méthode appelée à chaque message reçu
    @Override
    public void onUpdateReceived(Update update) {
        if (!update.hasMessage()) return;
        Message message = update.getMessage();
        if (!message.hasText() && !message.hasPhoto()) return;
        long chatId = message.getChatId();
        try {
            sendTypingAction(chatId);
            sendTextMessage(chatId, askAgent(message, chatId));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // En cas d'erreur, on prévient l'utilisateur au lieu de rester sans réponse
    private String askAgent(Message message, long chatId) {
        try {
            return ebankAIAgent.chat(createPrompt(message), "telegram-" + chatId);
        } catch (Exception e) {
            log.error("Erreur de l'agent pour Telegram", e);
            return "Désolé, une erreur est survenue. Réessaie dans un instant.";
        }
    }

    // Un prompt peut contenir du texte et une image
    private Prompt createPrompt(Message message) throws TelegramApiException {
        if (!message.hasPhoto()) return new Prompt(message.getText());
        String caption = message.getCaption() == null ? "Que contient cette image ?" : message.getCaption();
        List<PhotoSize> photos = message.getPhoto();
        File file = execute(new GetFile(photos.get(photos.size() - 1).getFileId()));
        Media image = new Media(MimeTypeUtils.IMAGE_JPEG, new FileSystemResource(downloadFile(file)));
        return new Prompt(UserMessage.builder().text(caption).media(image).build());
    }

    private void sendTextMessage(long chatId, String text) throws TelegramApiException {
        for (int i = 0; i < text.length(); i += MAX_MESSAGE_LENGTH) {
            String part = text.substring(i, Math.min(text.length(), i + MAX_MESSAGE_LENGTH));
            execute(new SendMessage(String.valueOf(chatId), part));
        }
    }

    // Affiche « en train d'écrire » pendant que l'agent prépare la réponse
    private void sendTypingAction(long chatId) throws TelegramApiException {
        SendChatAction action = new SendChatAction();
        action.setChatId(chatId);
        action.setAction(ActionType.TYPING);
        execute(action);
    }

    @Override
    public String getBotUsername() {
        return "EbankBot";
    }
}
