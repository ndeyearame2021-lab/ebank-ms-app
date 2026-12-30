package org.example.ebankbot.agents;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
public class EbankAIAgent {
    private ChatClient chatClient;

    public EbankAIAgent(ChatClient.Builder chatClient, ChatMemory chatMemory, ToolCallbackProvider tools) {
        this.chatClient = chatClient
                .defaultSystem("""
                        Vous êtes un assistant qui se charge de répondre aux questions
                        de l'utilisateur à propos des clients et des comptes bancaires
                        en fonction du contexte fourni.
                        Utilisez les tools disponibles pour lire ou ajouter des données.
                        Si aucun contexte n'est fourni, répondez avec JE NE SAIS PAS.
                        """)
                .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
                .defaultToolCallbacks(tools)
                .build();
    }

    public String chat(Prompt prompt) {
        return chat(prompt, "default");
    }

    public String chat(Prompt prompt, String conversationId) {
        return chatClient.prompt(prompt)
                // Spring AI 2.0 : la mémoire exige un identifiant de conversation
                .advisors(a -> a.param(ChatMemory.CONVERSATION_ID, conversationId))
                .call()
                .content();
    }

    // Même chose en streaming : la réponse arrive morceau par morceau
    public Flux<String> chatStream(Prompt prompt) {
        return chatClient.prompt(prompt)
                .advisors(a -> a.param(ChatMemory.CONVERSATION_ID, "default"))
                .stream()
                .content()
                // Sinon, après un appel de tool, tous les morceaux arrivent d'un coup à la fin
                .onBackpressureBuffer();
    }
}
