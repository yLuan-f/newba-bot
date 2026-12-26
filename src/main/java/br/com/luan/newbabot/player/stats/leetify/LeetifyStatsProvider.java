package br.com.luan.newbabot.player.stats.leetify;

import br.com.luan.newbabot.player.stats.exceptions.StatsSourceUnavailableException;
import br.com.luan.newbabot.player.stats.models.PlayerStats;
import br.com.luan.newbabot.player.stats.providers.PlayerStatsProvider;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;


@Component
public class LeetifyStatsProvider implements PlayerStatsProvider{

    private final RestClient client;

    private final LeetifyStatsMapper mapper;

    public LeetifyStatsProvider(RestClient client, LeetifyStatsMapper mapper) {
        this.client = client;
        this.mapper = mapper;
    }

    @Override
    public PlayerStats getPlayerStats(String steamId64) {
        LeetifyResponse profile = client.get()
                .uri(u -> u.path("/v3/profile").queryParam("steam64_id", steamId64).build())
                .retrieve()
                .body(LeetifyResponse.class);


        if (profile == null) {
            throw  new StatsSourceUnavailableException("Empty response.");
        }

        return mapper.toPlayerStats(profile);
    }
}
