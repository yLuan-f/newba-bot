package br.com.luan.newbabot.discord.commands;

import br.com.luan.newbabot.discord.embed.ProfileEmbedFactory;
import br.com.luan.newbabot.player.exceptions.UnlinkedPlayerException;
import br.com.luan.newbabot.player.stats.exceptions.StatsProfileNotFoundException;
import br.com.luan.newbabot.player.stats.exceptions.StatsSourceUnavailableException;
import br.com.luan.newbabot.player.stats.models.PlayerStats;
import br.com.luan.newbabot.player.useCases.PlayerProfileUseCase;
import lombok.extern.slf4j.Slf4j;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class ProfileCommand extends ListenerAdapter{
    private final PlayerProfileUseCase playerProfileUseCase;

    private final ProfileEmbedFactory factory;

    public ProfileCommand(PlayerProfileUseCase playerProfileUseCase, ProfileEmbedFactory factory) {
        this.playerProfileUseCase = playerProfileUseCase;
        this.factory = factory; }

    @Override
    public void onSlashCommandInteraction(SlashCommandInteractionEvent event) {
        if (!event.getName().equals("profile")) return;
        event.deferReply(true).queue();
        String discordId = event.getUser().getId();

        try {
            PlayerStats stats = playerProfileUseCase.execute(discordId);
            event.getHook().sendMessageEmbeds(factory.build(stats, event.getUser())).queue();
        } catch (UnlinkedPlayerException ex) {
            response(event, "Player not found. Please type /link.");
        } catch (StatsSourceUnavailableException ex) {
            response(event, "Source unavailable now. Try again later.");
        } catch (StatsProfileNotFoundException ex) {
            response(event, "Player stats not found in Leetify. Create Leetiy account ");
        } catch (Exception ex) {
            ProfileCommand.log.error("Unexpected error in Source/Stats", ex);
            response(event, "Something went wrong. Please try again.");
        }
    }
    private void response(SlashCommandInteractionEvent event, String ex) {
        event.getHook().sendMessage(ex).queue();
    }
}
