package com.ayshriv.springai.config;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.session.DefaultSessionService;
import org.springframework.ai.session.InMemorySessionRepository;
import org.springframework.ai.session.SessionService;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.ai.session.jdbc.JdbcSessionRepository;
import org.springframework.ai.session.compaction.TurnCountTrigger;
import org.springframework.ai.session.compaction.WindowCompactionStrategy;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatMemoryChatClientConfig {

    @Bean
    public SessionService sessionService() {
        return DefaultSessionService.builder()
                .sessionRepository(InMemorySessionRepository.builder().build())
                .build();
    }

    @Bean("chatMemoryChatClient")
    public ChatClient chatClient(ChatClient.Builder chatClientBuilder, SessionService sessionService) {
        return chatClientBuilder
                .defaultAdvisors(SessionAdvisors.builder(sessionService)
                        .compaction(new TurnCountTrigger(20),
                                WindowCompactionStrategy.builder().lastTurns(10).build())
                        .build())
                .build();
    }

    @Bean
    public SessionService jdbcSessionService(JdbcSessionRepository jdbcSessionRepository) {
        return DefaultSessionService.builder()
                .sessionRepository(jdbcSessionRepository)
                .build();
    }

    @Bean("chatMemoryDbChatClient")
    public ChatClient chatMemoryDbChatClient(ChatClient.Builder chatClientBuilder,
            @Qualifier("jdbcSessionService") SessionService jdbcSessionService) {
        return chatClientBuilder
                .defaultAdvisors(SessionAdvisors.builder(jdbcSessionService)
                        .compaction(new TurnCountTrigger(20),
                                WindowCompactionStrategy.builder().lastTurns(10).build())
                        .build())
                .build();
    }
}
