package fr.dpeynot.mimir.clients.configs;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestClient;

@org.springframework.context.annotation.Configuration
public class MimirApiClientConfiguration {

    @Value("${mimir.api.url}")
    private String mimirUrl;



    @Bean
    public RestClient mimir() {
        RestClient restClient = RestClient.builder()
                .baseUrl(mimirUrl)
                .build();
        return restClient;
    }
}
