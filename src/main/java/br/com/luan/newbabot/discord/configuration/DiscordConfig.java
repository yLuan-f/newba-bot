package br.com.luan.newbabot.discord.configuration;

import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.entities.Guild;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import net.dv8tion.jda.api.interactions.commands.OptionType;
import net.dv8tion.jda.api.interactions.commands.build.Commands;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DiscordConfig {

    @Bean
    public JDA jda(@Value("${DISCORD_TOKEN}") String token,
                   @Value("${DISCORD_GUILD_ID}") String guildID,
                   List<ListenerAdapter> listeners) throws InterruptedException{
        JDA jda = JDABuilder.createLight(token)
                .addEventListeners(listeners.toArray())
                .build()
                .awaitReady();

        Guild guild = jda.getGuildById(guildID);
        if (guild != null) {
            guild.updateCommands()
                    .addCommands(Commands.slash("ping", "Check if the bot is online!"))
                    .addCommands(Commands.slash("link", "Link Steam and Discord").addOption(OptionType.STRING, "steamid", "Your Steam Id", true))
                    .addCommands(Commands.slash("profile", "Displays your linked SteamID64 and profile info"))

                    .queue();
        }
        return jda;
    }
}
