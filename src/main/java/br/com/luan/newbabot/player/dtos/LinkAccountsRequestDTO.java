package br.com.luan.newbabot.player.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class LinkAccountsRequestDTO {

    @NotBlank(message = "Discord ID cannot be blank.")
    @Pattern(regexp = "^$|^\\d{17,20}$", message = "Invalid Discord ID format.")
    private String discordId;


    @NotBlank(message = "Steam Id cannot be blank.")
    @Pattern(regexp = "^$|^7656119\\d{10}$",message = "Invalid Steam ID format.")
    private String steamId64;
}
