package com.ayshriv.springai.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ChatMemoryChatController {

    private final ChatClient chatClient;

    public ChatMemoryChatController(@Qualifier("chatMemoryChatClient") ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @GetMapping("/chat-memory")
    public String chatMemory(@RequestHeader String username,
            @RequestParam("message") String message) {
        return chatClient.prompt()
                .user(message)
                .advisors(SessionAdvisors.session(username))
                .call()
                .content();
    }
}
