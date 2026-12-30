package org.example.ebankbot.controllers;

import org.example.ebankbot.agents.EbankAIAgent;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
public class EbankChatbotController {
    private EbankAIAgent ebankAIAgent;

    public EbankChatbotController(EbankAIAgent ebankAIAgent) {
        this.ebankAIAgent = ebankAIAgent;
    }
    @GetMapping(value = "/chat", produces = MediaType.TEXT_PLAIN_VALUE)
    public String chat(
            @RequestParam(name = "query", defaultValue = "Bonjour") String query) {
       return ebankAIAgent.chat(new Prompt(query));
    }

    @GetMapping(value = "/chatStream", produces = "text/plain;charset=UTF-8")
    public ResponseEntity<Flux<String>> chatStream(
            @RequestParam(name = "query", defaultValue = "Bonjour") String query) {
        return ResponseEntity.ok()
                // Sans cet en-tête, Chrome attend 1024 octets avant d'afficher les premiers morceaux
                .header("X-Content-Type-Options", "nosniff")
                .body(ebankAIAgent.chatStream(new Prompt(query)));
    }
}
