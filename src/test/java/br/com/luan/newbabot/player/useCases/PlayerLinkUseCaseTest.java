package br.com.luan.newbabot.player.useCases;

import br.com.luan.newbabot.player.dtos.LinkAccountsRequestDTO;
import br.com.luan.newbabot.player.exceptions.DiscordPlayerExistsException;
import br.com.luan.newbabot.player.exceptions.SteamPlayerExistsException;
import br.com.luan.newbabot.player.repositories.PlayerRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(org.mockito.junit.jupiter.MockitoExtension.class)
public class PlayerLinkUseCaseTest {

    @Mock
    PlayerRepository playerRepository;

    @InjectMocks
    PlayerLinkUseCase playerLinkUseCase;

    private static final String FAKE_STEAM_ID = "76561190000000000";
    private static final String FAKE_DISCORD_ID = "98765432109876543";


    @Test
    public void must_throw_exception_when_discord_is_linked() {
        LinkAccountsRequestDTO dto = new LinkAccountsRequestDTO();
        dto.setDiscordId(FAKE_DISCORD_ID);
        dto.setSteamId64(FAKE_STEAM_ID);

        when(playerRepository.existsByDiscordId(FAKE_DISCORD_ID)).thenReturn(true);

        assertThrows(DiscordPlayerExistsException.class, () ->
                playerLinkUseCase.execute(dto));
    }

    @Test
    public void must_throw_exception_when_steam_is_linked() {
        LinkAccountsRequestDTO dto = new LinkAccountsRequestDTO();
        dto.setDiscordId(FAKE_DISCORD_ID);
        dto.setSteamId64(FAKE_STEAM_ID);

        when(playerRepository.existsBySteamId64(FAKE_STEAM_ID)).thenReturn(true);

        assertThrows(SteamPlayerExistsException.class, () ->
                playerLinkUseCase.execute(dto));
    }

    @Test
    public void should_create_a_new_link_when_ids_are_not_linked() {
        when(playerRepository.existsByDiscordId(FAKE_DISCORD_ID)).thenReturn(false);
        when(playerRepository.existsBySteamId64(FAKE_STEAM_ID)).thenReturn(false);

        LinkAccountsRequestDTO dto = new LinkAccountsRequestDTO();
        dto.setDiscordId(FAKE_DISCORD_ID);
        dto.setSteamId64(FAKE_STEAM_ID);

        playerLinkUseCase.execute(dto);
        verify(playerRepository, times(1)).save(any());


    }
}
