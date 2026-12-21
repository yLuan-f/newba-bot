package br.com.luan.newbabot.player.servicies;

import br.com.luan.newbabot.player.dtos.LinkAccountsRequestDTO;
import br.com.luan.newbabot.player.entities.PlayerEntity;
import br.com.luan.newbabot.player.exceptions.DiscordPlayerExistsException;
import br.com.luan.newbabot.player.exceptions.SteamPlayerExistsException;
import br.com.luan.newbabot.player.repositories.PlayerRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

@Service
@Validated
public class PlayerLinkService {

    private final PlayerRepository playerRepository;

    public PlayerLinkService(PlayerRepository playerRepository) { this.playerRepository = playerRepository; }

    @Transactional
    public void linkPlayer(@Valid LinkAccountsRequestDTO requestDTO) {
        if (playerRepository.existsByDiscordId(requestDTO.getDiscordId())) {
            throw new DiscordPlayerExistsException("The Discord ID is already linked.");
        }
        if (playerRepository.existsBySteamId64(requestDTO.getSteamId64())) {
            throw new SteamPlayerExistsException("The Steam ID is already linked.");
        }

        PlayerEntity player =  new PlayerEntity();

        player.setDiscordId(requestDTO.getDiscordId());
        player.setSteamId64(requestDTO.getSteamId64());
        playerRepository.save(player);
    }
}
