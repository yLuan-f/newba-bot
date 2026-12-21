package br.com.luan.newbabot.player.exceptions;

public class SteamPlayerExistsException extends RuntimeException {
    public SteamPlayerExistsException(String message) {
        super(message);
    }
}
