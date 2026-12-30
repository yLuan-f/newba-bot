package br.com.luan.newbabot.discord.embed;

import br.com.luan.newbabot.discord.formatting.StatsFormat;
import br.com.luan.newbabot.player.stats.models.PlayerStats;
import net.dv8tion.jda.api.EmbedBuilder;
import net.dv8tion.jda.api.entities.MessageEmbed;
import net.dv8tion.jda.api.entities.User;
import org.springframework.stereotype.Component;

import java.awt.*;

@Component
public class ProfileEmbedFactory {

    Double score100AVG = 50.0;
    Double percentAVG = 50.0;
    Double scoreSignal100AVG = 50.0;

    public MessageEmbed build(PlayerStats stats, User user) {
        return new EmbedBuilder()
                .setTitle("Profile of " + user.getName())
                .setThumbnail(user.getEffectiveAvatarUrl())
                .addField("Leetify Rating", StatsFormat.scoreWithSignalAvg(stats.leetify(), scoreSignal100AVG), true)
                .addField("Aim", StatsFormat.score100WithAvg(stats.aim(), score100AVG), true)
                .addField("Positioning", StatsFormat.score100WithAvg(stats.positioning(), score100AVG), true)
                .addField("Utility", StatsFormat.score100WithAvg(stats.utility(), score100AVG), true)
                .addField("CT Opening Duel Success", StatsFormat.percentWithAvg(stats.ctOpeningDuelSuccessPercentage(), percentAVG), true)
                .addField("T Opening Duel Success", StatsFormat.percentWithAvg(stats.tOpeningDuelSuccessPercentage(), percentAVG), true)
                .addField("Trade Kill Success", StatsFormat.percent(stats.tradeKillSuccessPercentage()), true)
                .addField("Reaction Time", StatsFormat.milliseconds(stats.reactionTimeMs()), true)
                .setFooter("Data Provided by Leetify", "https://cdn.brandfetch.io/domain/leetify.com/fallback/lettermark/theme/dark/h/400/w/400/icon?c=1bfwsmEH20zzEfSNTed")
                .setColor(Color.DARK_GRAY)
                .build();
    }

}
