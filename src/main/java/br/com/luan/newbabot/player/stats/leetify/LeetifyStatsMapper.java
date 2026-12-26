package br.com.luan.newbabot.player.stats.leetify;

import br.com.luan.newbabot.player.stats.models.PlayerStats;
import org.springframework.stereotype.Component;

import java.util.function.Function;

@Component
public class LeetifyStatsMapper {
    public PlayerStats toPlayerStats(LeetifyResponse profile) {

        Double leetify = get(profile.ranks(), LeetifyResponse.Ranks::leetify);
        Double aim = get(profile.rating(), LeetifyResponse.Rating::aim);
        Double positioning = get(profile.rating(), LeetifyResponse.Rating::positioning);
        Double utility = get(profile.rating(), LeetifyResponse.Rating::utility);
        Double ctOpeningDuelSuccessPercentage = get(profile.stats(), LeetifyResponse.Stats::ctOpeningDuelSuccessPercentage);
        Double tOpeningDuelSuccessPercentage = get(profile.stats(), LeetifyResponse.Stats::tOpeningDuelSuccessPercentage);
        Double tradeKillSuccessPercentage = get(profile.stats(), LeetifyResponse.Stats::tradeKillSuccessPercentage);
        Double reactionTimeMs = get(profile.stats(), LeetifyResponse.Stats::reactionTimeMs);

        return new PlayerStats(leetify, aim, positioning, utility, ctOpeningDuelSuccessPercentage, tOpeningDuelSuccessPercentage, tradeKillSuccessPercentage, reactionTimeMs);
    }

    private <B> Double get(B block, Function<B, Double> camp) {
        return block == null ? null : camp.apply(block);
    }
}

