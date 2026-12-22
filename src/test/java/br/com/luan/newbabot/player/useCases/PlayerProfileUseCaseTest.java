package br.com.luan.newbabot.player.useCases;

import br.com.luan.newbabot.player.entities.PlayerEntity;
import br.com.luan.newbabot.player.exceptions.UnlinkedPlayerException;
import br.com.luan.newbabot.player.repositories.PlayerRepository;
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

    @InjectMocks
    PlayerProfileUseCase playerProfile;

    @Test
    public void should_return_steamId() {
        PlayerEntity player = new PlayerEntity();
        player.setDiscordId("98765432109876543");
        player.setSteamId64("76561190987654321");

        when(playerRepository.findByDiscordId("98765432109876543")).thenReturn(Optional.of(player));

        var result = playerProfile.execute("98765432109876543");

        assertEquals("76561190987654321", result);
    }

    @Test
    public void must_throw_exception_when_discord_is_not_linked() {
        when(playerRepository.findByDiscordId("98765432109876543")).thenReturn(Optional.empty());

        assertThrows(UnlinkedPlayerException.class, () -> playerProfile.execute("98765432109876543"));
    }
}
