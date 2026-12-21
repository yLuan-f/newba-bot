package br.com.luan.newbabot.player.dtos;

import java.time.Instant;

public record ErrorResponseDTO(int status, String error, String message, Instant timestamp) { }
