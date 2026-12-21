package br.com.luan.newbabot.player.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "player")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class PlayerEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "discord_id", nullable = false, unique = true)
    private String discordId;

    @Column(name = "steam_id64", nullable = false, unique = true)
    private String steamId64;
}
