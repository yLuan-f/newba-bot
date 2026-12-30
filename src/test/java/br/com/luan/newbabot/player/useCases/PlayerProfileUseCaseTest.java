package br.com.luan.newbabot.player.useCases;

import br.com.luan.newbabot.player.entities.PlayerEntity;
import br.com.luan.newbabot.player.exceptions.UnlinkedPlayerException;
import br.com.luan.newbabot.player.repositories.PlayerRepository;
import br.com.luan.newbabot.player.stats.providers.PlayerStatsProvider;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(org.mockito.junit.jupiter.MockitoExtension.class)
public class PlayerProfileUseCaseTest {

    @Mock
    PlayerRepository playerRepository;

    @Mock
    PlayerStatsProvider provider;

    @InjectMocks
    PlayerProfileUseCase playerProfile;

    private static final String FAKE_STEAM_ID = "76561190000000000";
    private static final String FAKE_DISCORD_ID = "98765432109876543";

    @Test
    public void should_return_steamId() {
        PlayerEntity player = new PlayerEntity();
        player.setDiscordId(FAKE_DISCORD_ID);
        player.setSteamId64(FAKE_STEAM_ID);

        when(playerRepository.findByDiscordId(FAKE_DISCORD_ID)).thenReturn(Optional.of(player));

        var result = playerProfile.execute(FAKE_DISCORD_ID);

        assertEquals(FAKE_STEAM_ID, result);
    }

    @Test
    public void must_throw_exception_when_discord_is_not_linked() {
        when(playerRepository.findByDiscordId(FAKE_DISCORD_ID)).thenReturn(Optional.empty());

        assertThrows(UnlinkedPlayerException.class, () -> playerProfile.execute(FAKE_DISCORD_ID));
    }
}
