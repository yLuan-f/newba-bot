package br.com.luan.newbabot.player.useCases;

import br.com.luan.newbabot.player.entities.PlayerEntity;
import br.com.luan.newbabot.player.exceptions.UnlinkedPlayerException;
import br.com.luan.newbabot.player.repositories.PlayerRepository;
import org.springframework.stereotype.Service;

@Service
public class PlayerProfileUseCase {

    private final PlayerRepository playerRepository;

    public PlayerProfileUseCase(PlayerRepository playerRepository) { this.playerRepository = playerRepository; }

    public String execute(String discordId) {
        PlayerEntity player = playerRepository.findByDiscordId(discordId)
                .orElseThrow(() -> new UnlinkedPlayerException("Player not registered. Type /link"));
        return player.getSteamId64();
    }
}
