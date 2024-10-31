package es.us.dp1.l4_04_24_25.your_game_name.match;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import es.us.dp1.l4_04_24_25.your_game_name.model.NamedEntity;
import es.us.dp1.l4_04_24_25.your_game_name.player.Player;
import es.us.dp1.l4_04_24_25.your_game_name.user.User;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@EqualsAndHashCode(of = "id")
public class Match extends NamedEntity {
    
    private String code;
    private LocalDateTime start;
    private LocalDateTime finish;

    private Integer numberOfPlayers; // Nuevo campo para el número de jugadores

    @OneToMany
    @JoinColumn(name = "match_id")
    private List<Player> players; 

    public void addPlayer(Player player) {
        this.players.add(player);
    }

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}