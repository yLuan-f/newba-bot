package br.com.luan.newbabot.player.stats.leetify;

import br.com.luan.newbabot.player.stats.exceptions.StatsProfileNotFoundException;
import br.com.luan.newbabot.player.stats.exceptions.StatsSourceUnavailableException;
import br.com.luan.newbabot.player.stats.models.PlayerStats;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestClient;

import java.net.SocketTimeoutException;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.*;

public class LeetifyStatsProviderTest {

    private MockRestServiceServer server;
    LeetifyStatsProvider provider;

    private static final String FAKE_ID = "76561190000000000";
    private static final String FAKE_URL = "http://fake-newba/v3/profile?steam64_id=" + FAKE_ID;

    @BeforeEach
    void setup() {
        RestClient.Builder builder = RestClient.builder().baseUrl("http://fake-newba");
            server = MockRestServiceServer.bindTo(builder).build();
            provider = new LeetifyStatsProvider(builder.build(), new LeetifyStatsMapper());
    }

    @Test
    void should_throw_unavailable_when_source_returns_500() {
        server.expect(requestTo(FAKE_URL))
                .andRespond(withServerError());

        assertThrows(StatsSourceUnavailableException.class, () -> provider.getPlayerStats(FAKE_ID));

        server.verify();
    }

    @Test
    void should_throw_unavailable_when_source_returns_429() {
        server.expect(requestTo(FAKE_URL))
                .andRespond(withTooManyRequests());

        assertThrows(StatsSourceUnavailableException.class, () -> provider.getPlayerStats(FAKE_ID));

        server.verify();
    }

    @Test
    void should_throw_unavailable_when_source_returns_503() {
        server.expect(requestTo(FAKE_URL))
                .andRespond(withStatus(HttpStatus.SERVICE_UNAVAILABLE));

        assertThrows(StatsSourceUnavailableException.class, () -> provider.getPlayerStats(FAKE_ID));

        server.verify();
    }

    @Test
    void should_throw_not_found_when_source_returns_404() {
        server.expect(requestTo(FAKE_URL))
                .andRespond(withStatus(HttpStatus.NOT_FOUND));

        assertThrows(StatsProfileNotFoundException.class,
                () -> provider.getPlayerStats(FAKE_ID));

        server.verify();
    }

    @Test
    void should_throw_unavailable_when_source_returns_401() {
        server.expect(requestTo(FAKE_URL))
                .andRespond(withStatus(HttpStatus.UNAUTHORIZED));

        assertThrows(StatsSourceUnavailableException.class, () -> provider.getPlayerStats(FAKE_ID));

        server.verify();
    }

    @Test
    void should_throw_unavailable_when_connection_fails() {
        server.expect(requestTo(FAKE_URL))
                .andRespond(withException(new SocketTimeoutException("Read timed out")));

        StatsSourceUnavailableException erro = assertThrows(StatsSourceUnavailableException.class,
                () -> provider.getPlayerStats(FAKE_ID));

        assertNotNull(erro.getCause());
        server.verify();
    }

    @Test
    void should_emit_success_when_the_connection_is_successful() {
        String json = """
         {
           "ranks": { "leetify": -10 },
           "rating": { "aim": 10.0, "positioning": 20.0 , "utility": 30.0 },
           "stats": { "ct_opening_duel_success_percentage": 40.0, "t_opening_duel_success_percentage": 50.0, "trade_kills_success_percentage": 60.0,"reaction_time_ms": 500 }
         }
         """;

        server.expect(requestTo(FAKE_URL))
                .andRespond(withSuccess(json, MediaType.APPLICATION_JSON));

        PlayerStats stats = provider.getPlayerStats(FAKE_ID);

        assertEquals(-10, stats.leetify());
        assertEquals(10.0, stats.aim());
        assertEquals(20.0, stats.positioning());
        assertEquals(30.0, stats.utility());
        assertEquals(40.0, stats.ctOpeningDuelSuccessPercentage());
        assertEquals(50.0, stats.tOpeningDuelSuccessPercentage());
        assertEquals(60.0, stats.tradeKillSuccessPercentage());
        assertEquals(500, stats.reactionTimeMs());

        server.verify();
    }
}
