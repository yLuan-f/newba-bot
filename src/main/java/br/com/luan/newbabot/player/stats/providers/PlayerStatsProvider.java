package br.com.luan.newbabot.player.stats.providers;

import br.com.luan.newbabot.player.stats.exceptions.StatsProfileNotFoundException;
import br.com.luan.newbabot.player.stats.exceptions.StatsSourceUnavailableException;
import br.com.luan.newbabot.player.stats.models.PlayerStats;

public interface PlayerStatsProvider {

    /**
     * @throws StatsProfileNotFoundException if player does not exist in source
     * @throws StatsSourceUnavailableException if sourcer is not available
     */

    PlayerStats getPlayerStats(String steamId64);
}
