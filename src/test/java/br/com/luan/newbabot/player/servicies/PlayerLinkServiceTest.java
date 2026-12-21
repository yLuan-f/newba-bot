package br.com.luan.newbabot.player.servicies;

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
public class PlayerLinkServiceTest {

    @Mock
    PlayerRepository playerRepository;

    @InjectMocks
    PlayerLinkService playerLinkService;

    @Test
    public void must_throw_exception_when_discord_is_linked() {
        LinkAccountsRequestDTO dto = new LinkAccountsRequestDTO();
        dto.setDiscordId("98765432109876543");
        dto.setSteamId64("76561190987654321");

        when(playerRepository.existsByDiscordId("98765432109876543")).thenReturn(true);

        assertThrows(DiscordPlayerExistsException.class, () ->
                playerLinkService.linkPlayer(dto));
    }

    @Test
    public void must_throw_exception_when_steam_is_linked() {
        LinkAccountsRequestDTO dto = new LinkAccountsRequestDTO();
        dto.setDiscordId("98765432109876543");
        dto.setSteamId64("76561190987654321");

        when(playerRepository.existsBySteamId64("76561190987654321")).thenReturn(true);

        assertThrows(SteamPlayerExistsException.class, () ->
                playerLinkService.linkPlayer(dto));
    }

    @Test
    public void should_create_a_new_link_when_ids_are_not_linked() {
        when(playerRepository.existsByDiscordId("98765432109876543")).thenReturn(false);
        when(playerRepository.existsBySteamId64("76561190987654321")).thenReturn(false);

        LinkAccountsRequestDTO dto = new LinkAccountsRequestDTO();
        dto.setDiscordId("98765432109876543");
        dto.setSteamId64("76561190987654321");

        playerLinkService.linkPlayer(dto);
        verify(playerRepository, times(1)).save(any());


    }
}
