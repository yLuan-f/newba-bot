package br.com.luan.newbabot.player.exceptions;

public class DiscordPlayerExistsException extends RuntimeException {
    public DiscordPlayerExistsException(String message) {
        super(message);
    }
}
