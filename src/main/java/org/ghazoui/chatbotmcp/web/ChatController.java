package org.ghazoui.chatbotmcp.web;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
public class ChatController {

    // c'est avec ChatClient on peux communiquer avec les LLMs (Gemini)
    private ChatClient chatClient;

    public ChatController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    //méthode qui permet de recevoire la question de l'utilisateur
    @GetMapping("/chat")
    public Flux<String> chat(String query) {
        return chatClient.prompt()
                .user(query)
                // envoyer la question vers le LLM
                .stream()
                // la réponse du LLM
                .content();
    }
}



/*
il y a deux maniére pour communiquer avec les LLMs:
- de maniére bloquante (call()) : tu dit à l'LLM répond moi à cette questio,
et tu attends jusqu'il génére tous la réponse, aprés vous prener la réponse.

- de maniére non-bloquante (stream()) : quand il réponde,
 je recois la réponse directement

 */


/*

@GetMapping("/chat")
    public String chat(String query) {
        return chatClient.prompt()
                .user(query)
                // envoyer la question vers le LLM
                .call()
                // la réponse du LLM
                .content();
    }
 */
