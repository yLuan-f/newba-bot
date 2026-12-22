package br.com.luan.newbabot.discord.commands;

import br.com.luan.newbabot.player.exceptions.UnlinkedPlayerException;
import br.com.luan.newbabot.player.useCases.PlayerProfileUseCase;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import org.springframework.stereotype.Component;

@Component
public class ProfileCommand extends ListenerAdapter{
    private final PlayerProfileUseCase playerProfileUseCase;

    public ProfileCommand(PlayerProfileUseCase playerProfileUseCase) { this.playerProfileUseCase = playerProfileUseCase; }

    @Override
    public void onSlashCommandInteraction(SlashCommandInteractionEvent event) {
        if (!event.getName().equals("profile")) return;
        String discordId = event.getUser().getId();

        try {
            String steamID = playerProfileUseCase.execute(discordId);
            event.reply("Your linked SteamId is:" + steamID).setEphemeral(true).queue();
        } catch (UnlinkedPlayerException ex) {
            event.reply(ex.getMessage()).setEphemeral(true).queue();
        }
    }
}
