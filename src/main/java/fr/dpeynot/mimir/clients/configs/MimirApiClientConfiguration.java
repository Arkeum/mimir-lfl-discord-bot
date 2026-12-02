package fr.dpeynot.mimir.clients.configs;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class MimirApiClientConfiguration {
    @Value("${mimir.api.url}")
    private String mimirUrl;

    @Bean
    public RestClient mimirClient() {
        return RestClient.builder()
                .baseUrl(mimirUrl)
                .build();
    }
}
