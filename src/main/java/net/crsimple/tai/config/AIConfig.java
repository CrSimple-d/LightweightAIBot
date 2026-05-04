package net.crsimple.tai.config;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.web.reactive.function.client.WebClient;

@Getter
@Configuration
@PropertySource("classpath:ai.properties")
public class AIConfig {
    @Value("${url}")
    private String url;
    @Value("${request}")
    private String request;
    @Value("${model}")
    private String model;
    @Value("${system_prompt}")
    private String systemPrompt;

    @Bean
    public WebClient webClient() {
        return WebClient.create(url);
    }
}
