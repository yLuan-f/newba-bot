package br.com.luan.newbabot.discord.formatting;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class StatsFormatTest {

    @Test
    public void should_format_percent_with_comma() {
        assertEquals("12,5%", StatsFormat.percent(12.5));
    }

    @Test
    public void should_return_nd_when_percent_is_null() {
        assertEquals("N/D", StatsFormat.percent(null));
    }
}
