package br.com.luan.newbabot.player.stats.leetify;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record LeetifyResponse(
        Ranks ranks,
        Rating rating,
        Stats stats) {

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Ranks(Double leetify){ }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Rating(Double aim,
                         Double positioning,
                         Double utility){ }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Stats(@JsonProperty("ct_opening_duel_success_percentage") Double ctOpeningDuelSuccessPercentage,
                        @JsonProperty("t_opening_duel_success_percentage") Double tOpeningDuelSuccessPercentage,
                        @JsonProperty("trade_kills_success_percentage") Double tradeKillSuccessPercentage,
                        @JsonProperty("reaction_time_ms") Double reactionTimeMs){ }
}
