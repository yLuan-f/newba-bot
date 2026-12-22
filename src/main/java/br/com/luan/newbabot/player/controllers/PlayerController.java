package br.com.luan.newbabot.player.controllers;

import br.com.luan.newbabot.player.dtos.LinkAccountsRequestDTO;
import br.com.luan.newbabot.player.useCases.PlayerLinkUseCase;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/player")
public class PlayerController {

    private final PlayerLinkUseCase playerLinkUseCase;

    public PlayerController(PlayerLinkUseCase playerLinkUseCase) {
        this.playerLinkUseCase = playerLinkUseCase;
    }
    @PostMapping("/link")
    public ResponseEntity<Void> linkPlayer(@Valid @RequestBody LinkAccountsRequestDTO requestDTO) {
        playerLinkUseCase.execute(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
