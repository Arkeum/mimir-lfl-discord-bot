package fr.dpeynot.mimir.clients;

import fr.dpeynot.mimir.clients.configs.MimirApiClientConfiguration;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@AllArgsConstructor
@Component
public class MimirApiClient {
    private final RestClient mimirClient;
}
