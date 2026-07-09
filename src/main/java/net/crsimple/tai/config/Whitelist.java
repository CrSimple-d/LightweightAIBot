package net.crsimple.tai.config;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

import java.util.List;

@Getter
@Configuration
@PropertySource("classpath:whitelist.properties")
public class Whitelist {
    @Value("${enabled}")
    private boolean enabled;
    @Value("#{'${whitelist}'.split(',')}")
    private List<String> whitelist;
}
