package br.com.luan.newbabot.player.controllers;

import br.com.luan.newbabot.player.dtos.LinkAccountsRequestDTO;
import br.com.luan.newbabot.player.servicies.PlayerLinkService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/players")
public class PlayerController {

    private final PlayerLinkService playerLinkService;

    public PlayerController(PlayerLinkService playerLinkService) {
        this.playerLinkService = playerLinkService;
    }
    @PostMapping("/link")
    public ResponseEntity<Void> linkPlayer(@Valid @RequestBody LinkAccountsRequestDTO requestDTO) {
        playerLinkService.linkPlayer(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
