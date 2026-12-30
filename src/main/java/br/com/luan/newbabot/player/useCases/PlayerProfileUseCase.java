package br.com.luan.newbabot.player.useCases;

import br.com.luan.newbabot.player.entities.PlayerEntity;
import br.com.luan.newbabot.player.exceptions.UnlinkedPlayerException;
import br.com.luan.newbabot.player.repositories.PlayerRepository;
import br.com.luan.newbabot.player.stats.models.PlayerStats;
import br.com.luan.newbabot.player.stats.providers.PlayerStatsProvider;
import org.springframework.stereotype.Service;

@Service
public class PlayerProfileUseCase {

    private final PlayerStatsProvider provider;

    private final PlayerRepository repository;

    public PlayerProfileUseCase(PlayerStatsProvider provider, PlayerRepository repository) {
        this.provider = provider;
        this.repository = repository; }

    public PlayerStats execute(String discordId) {
        PlayerEntity player = repository.findByDiscordId(discordId)
                .orElseThrow(() -> new UnlinkedPlayerException("Player not registered. Type /link"));

        var steamId = player.getSteamId64();

        return provider.getPlayerStats(steamId);
    }
}
