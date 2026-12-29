package org.example.ebankbot.discord;

import com.zgamelogic.discord.annotations.DiscordController;
import com.zgamelogic.discord.annotations.DiscordMapping;
import net.dv8tion.jda.api.entities.Message;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.utils.SplitUtil;
import org.example.ebankbot.agents.EbankAIAgent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.prompt.Prompt;

@DiscordController
public class DiscordBot {
    private static final Logger log = LoggerFactory.getLogger(DiscordBot.class);
    private EbankAIAgent ebankAIAgent;

    public DiscordBot(EbankAIAgent ebankAIAgent) {
        this.ebankAIAgent = ebankAIAgent;
    }

    // Méthode appelée à chaque message envoyé par un utilisateur Discord
    @DiscordMapping(Event = MessageReceivedEvent.class)
    public void onMessage(MessageReceivedEvent event) {
        // On ignore les messages envoyés par un bot (sinon il se répond à lui-même)
        if (event.getAuthor().isBot()) return;
        String query = event.getMessage().getContentRaw();
        if (query.isBlank()) return;
        event.getChannel().sendTyping().queue();
        String response = askAgent(query, event.getChannel().getId());
        // Discord limite un message à 2000 caractères : on découpe les longues réponses
        SplitUtil.split(response, Message.MAX_CONTENT_LENGTH, true,
                        SplitUtil.Strategy.NEWLINE, SplitUtil.Strategy.ANYWHERE)
                .forEach(part -> event.getChannel().sendMessage(part).queue());
    }

    // En cas d'erreur, on prévient l'utilisateur au lieu de rester sans réponse
    private String askAgent(String query, String channelId) {
        try {
            return ebankAIAgent.chat(new Prompt(query), "discord-" + channelId);
        } catch (Exception e) {
            log.error("Erreur de l'agent pour Discord", e);
            return "Désolé, une erreur est survenue. Réessaie dans un instant.";
        }
    }
}
