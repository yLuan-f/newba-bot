package br.com.luan.newbabot.player.stats.leetify;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

import java.time.Duration;

@Configuration
public class LeetifyConfig {

    @Bean
    RestClient leetifyRestClient(RestClient.Builder builder,
                                 @Value("${leetify.base-url}") String baseUrl,
                                 @Value("${leetify.api-key}") String apiKey) {

        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(Duration.ofSeconds(3));
        factory.setReadTimeout(Duration.ofSeconds(6));

        return builder
                .baseUrl(baseUrl)
                .defaultHeader("_leetify_key", apiKey)
                .requestFactory(factory)
                .build();
    }
}
