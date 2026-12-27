package br.com.luan.newbabot.discord.formatting;

import java.util.Locale;

public final class StatsFormat {
    private static final Locale PT_BR = Locale.of("pt", "BR");

    public static String percent (Double value) {
        return format(value, "%.1f%%");
    }

    public static String score100 (Double value) {
        return format(value, "%.1f / 100");
    }

    public static String scoreWithSignal (Double value) {
        return format(value, "%+.2f");
    }

    public static String milliseconds (Double value) {
        return format(value, "%.0f ms");
    }

    private static String format(Double value, String format) {
        return value == null ? "N/D" : String.format(PT_BR, format, value);
    }
}
