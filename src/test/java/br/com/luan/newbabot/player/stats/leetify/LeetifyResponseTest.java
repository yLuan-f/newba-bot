package br.com.luan.newbabot.player.stats.leetify;

import org.junit.jupiter.api.Test;
import tools.jackson.databind.json.JsonMapper;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class LeetifyResponseTest {
    private final JsonMapper mapper = JsonMapper.builder().build();

    @Test
    public void should_read_all_blocks_from_order_json() {
        String json = """
         {
           "ranks": { "leetify": -1232 },
           "rating": { "aim": 12.3, "positioning": 34.4 , "utility": 60.4 },
           "stats": { "ct_opening_duel_success_percentage": 13.3, "t_opening_duel_success_percentage": 432.4, "trade_kills_success_percentage": -1324.2,"reaction_time_ms": 234 }
         }
         """;

        LeetifyResponse response = mapper.readValue(json, LeetifyResponse.class);

        assertEquals(-1232, response.ranks().leetify());
        assertEquals(12.3, response.rating().aim());
        assertEquals(34.4, response.rating().positioning());
        assertEquals(60.4, response.rating().utility());
        assertEquals(13.3, response.stats().ctOpeningDuelSuccessPercentage());
        assertEquals(432.4, response.stats().tOpeningDuelSuccessPercentage());
        assertEquals(-1324.2, response.stats().tradeKillSuccessPercentage());
        assertEquals(234, response.stats().reactionTimeMs());
    }

    @Test
    public void should_ignore_unknown_fields_in_leetify_json() {
        String json = """
        {
         "ranks": { "leetify": -1232.1 },
         "new_field": "unknow"
        }
        """;
        LeetifyResponse response = mapper.readValue(json, LeetifyResponse.class);

        assertEquals(-1232.1, response.ranks().leetify());
    }

    @Test
    void should_return_null_rating_when_block_is_missing() {
        String json = """
                {
                "ranks": { "leetify": 123 },
                "stats": { "ct_opening_duel_success_percentage": 13.3}
                }
                """;

        LeetifyResponse response = mapper.readValue(json, LeetifyResponse.class);

        assertNull(response.rating());
        assertEquals(13.3, response.stats().ctOpeningDuelSuccessPercentage());
    }
}
