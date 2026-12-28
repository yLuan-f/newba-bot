package br.com.luan.newbabot.player.stats.exceptions;

public class StatsSourceUnavailableException extends RuntimeException {
    public StatsSourceUnavailableException(String message) { super(message);
    }

    public StatsSourceUnavailableException(String message, Throwable cause) {
        super(message, cause);
    }
}
