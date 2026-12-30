package br.com.luan.newbabot.discord.formatting;

import java.util.Locale;

public class StatsFormat {
    private static final Locale PT_BR = Locale.of("pt", "BR");

    public static String percent (Double value) {
        return format(value, "%.1f%%");
    }

    public static String percentWithAvg (Double value, Double average) {
        return withSubtext(percent(value), "Average: " + percent(average));
    }

    public static String score100 (Double value) {
        return format(value, "%.1f / 100");
    }

    public static String score100WithAvg (Double value, Double average) {
        return withSubtext(score100(value), "Average: " + score100(average));
    }

    public static String scoreWithSignal (Double value) {
        return format(value, "%+.2f");
    }

    public static String scoreWithSignalAvg (Double value, Double average) {
        return withSubtext(scoreWithSignal(value), "Average: " + scoreWithSignal(average));
    }

    public static String milliseconds (Double value) {
        return format(value, "%.0f ms");
    }


    private static String withSubtext(String mainValue, String reference) {
        return "**" + mainValue + "**\n-# " + reference;
    }

    private static String format(Double value, String format) {
        return value == null ? "N/A" : String.format(PT_BR, format, value);
    }
}
