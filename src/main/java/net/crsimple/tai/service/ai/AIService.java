package net.crsimple.tai.service.ai;

import net.crsimple.tai.config.AIConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class AIService {
    private final WebClient webClient;
    private final AIConfig config;

    @Autowired
    public AIService(WebClient webClient, AIConfig config) {
        this.webClient = webClient;
        this.config = config;
    }

    public Mono<AIResponse> sendRequest(String data) {
        return webClient.post()
                .uri(config.getRequest())
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(AIRequest.of(config,data))
                .retrieve()
                .bodyToMono(AIResponse.class);
    }

    private record AIRequest(String model, String system_prompt, String input) {
        public static AIRequest of(AIConfig config, String input) {
            return new AIRequest(config.getModel(), config.getSystemPrompt(), input);
        }
    }
}
