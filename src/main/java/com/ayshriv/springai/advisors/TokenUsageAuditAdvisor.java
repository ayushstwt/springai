package com.ayshriv.springai.advisors;

import org.slf4j.Logger;
import org.springframework.ai.chat.client.ChatClientRequest;
import org.springframework.ai.chat.client.ChatClientResponse;
import org.springframework.ai.chat.client.advisor.api.CallAdvisor;
import org.springframework.ai.chat.client.advisor.api.CallAdvisorChain;

public class TokenUsageAuditAdvisor implements CallAdvisor {

    private static final Logger logger = org.slf4j.LoggerFactory.getLogger(TokenUsageAuditAdvisor.class);

    @Override
    public ChatClientResponse adviseCall(ChatClientRequest chatClientRequest, CallAdvisorChain callAdvisorChain) {
        ChatClientResponse chatClientResponse=callAdvisorChain.nextCall(chatClientRequest);
        var chatResponse = chatClientResponse.chatResponse();
        if(chatResponse.getMetadata()!=null) {
            var usage = chatResponse.getMetadata().getUsage();
            if (usage != null) {
                logger.info("Token Usage: Prompt Tokens: {}, Completion Tokens: {}, Total Tokens: {}",
                        usage.getPromptTokens(), usage.getCompletionTokens(), usage.getTotalTokens());
            }
        }
        return chatClientResponse;
    }

    @Override
    public String getName() {
        return "TokenUsageAuditAdvisor";
    }

    @Override
    public int getOrder() {
        return 1;
    }
}
