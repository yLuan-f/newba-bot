package br.com.luan.newbabot.player.stats.leetify;

import br.com.luan.newbabot.player.stats.exceptions.StatsProfileNotFoundException;
import br.com.luan.newbabot.player.stats.exceptions.StatsSourceUnavailableException;
import br.com.luan.newbabot.player.stats.models.PlayerStats;
import br.com.luan.newbabot.player.stats.providers.PlayerStatsProvider;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;


@Slf4j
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
        LeetifyResponse response;
        try {
            response = client.get()
                    .uri(u -> u.path("/v3/profile").queryParam("steam64_id", steamId64).build())
                    .retrieve()
                    .onStatus(s -> s.value() == 404,
                            (req, res) -> {
                                throw new StatsProfileNotFoundException("Profile not found.");
                            })
                    .onStatus(s -> s.is5xxServerError() || s.value() == 429,
                            (req, res) -> {
                                throw new StatsSourceUnavailableException("Source is not available now. Try again later.");
                            })
                    .onStatus(s -> s.value() == 401,
                            (req, res) -> {
                                log.error("The API rejected the access key (401). Check LEETIFY_API_KEY.");
                                throw new StatsSourceUnavailableException("Source unavailable.");
                            })
                    .body(LeetifyResponse.class);
        }catch (ResourceAccessException ex) {
            log.warn("Failed to query the stats source: {}", ex.getMessage());
            throw new StatsSourceUnavailableException("Source unavailable", ex);
        }

        if (response == null) {
            throw  new StatsSourceUnavailableException("Empty response.");
        }

        return mapper.toPlayerStats(response);
    }
}
