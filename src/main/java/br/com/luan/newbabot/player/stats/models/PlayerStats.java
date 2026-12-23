package br.com.luan.newbabot.player.stats.models;

public record PlayerStats(
        Double leetify,
        Double aim,
        Double positioning,
        Double utility,
        Double ctOpeningDuelSuccessPercentage,
        Double tOpeningDuelSuccessPercentage,
        Double tradeKillSuccessPercentage,
        Double reactionTimeMs
) { }
