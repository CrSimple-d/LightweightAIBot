package net.crsimple.tai.config;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Getter
@Configuration
@PropertySource("classpath:bot.properties")
public class BotConfig {
    @Value("${token}")
    private String token;

    @Value("${username}")
    private String username;
}
