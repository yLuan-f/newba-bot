package br.com.luan.newbabot.player.repositories;

import br.com.luan.newbabot.player.entities.PlayerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PlayerRepository extends JpaRepository<PlayerEntity, Long> {

    Optional<PlayerEntity> findBySteamId64(String steamId64);
    boolean existsBySteamId64(String steamId64);

    Optional<PlayerEntity> findByDiscordId(String discordId);
    boolean existsByDiscordId(String discordId);
}
