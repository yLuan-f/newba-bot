package br.com.luan.newbabot.discord.commands;

import br.com.luan.newbabot.player.dtos.LinkAccountsRequestDTO;
import br.com.luan.newbabot.player.exceptions.DiscordPlayerExistsException;
import br.com.luan.newbabot.player.exceptions.SteamPlayerExistsException;
import br.com.luan.newbabot.player.servicies.PlayerLinkService;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class LinkCommand extends ListenerAdapter{

    private final PlayerLinkService playerLinkService;

    public LinkCommand(PlayerLinkService playerLinkService) {
        this.playerLinkService = playerLinkService;
    }

    @Override
    public void onSlashCommandInteraction(SlashCommandInteractionEvent event) {
        if (!event.getName().equals("link")) return;

        String steamId64 = event.getOption("steamid").getAsString();
        LinkAccountsRequestDTO dto = new LinkAccountsRequestDTO();
        dto.setDiscordId(event.getUser().getId());
        dto.setSteamId64(steamId64);

        try {
            playerLinkService.linkPlayer(dto);
            event.reply("Registration completed").setEphemeral(true).queue();
        } catch (DiscordPlayerExistsException | SteamPlayerExistsException ex) {
            event.reply(ex.getMessage()).setEphemeral(true).queue();
        } catch (ConstraintViolationException ex) {
            String errorMessage = ex.getConstraintViolations()
                    .stream()
                    .map(ConstraintViolation::getMessage)
                    .collect(Collectors.joining("; "));

            event.reply(errorMessage).setEphemeral(true).queue();
        }
    }
}
