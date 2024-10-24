package es.us.dp1.lx_xy_24_25.your_game_name.match;

import java.time.LocalDateTime;
import es.us.dp1.lx_xy_24_25.your_game_name.Player.Player;
import es.us.dp1.lx_xy_24_25.your_game_name.user.User;
import es.us.dp1.lx_xy_24_25.your_game_name.model.NamedEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import java.util.List;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@EqualsAndHashCode(of = "id")
public class Match extends NamedEntity{
    private String code;
    private LocalDateTime start;
    private LocalDateTime finish;

    @OneToMany
    @JoinColumn(name = "match_id")
    private List<Player> players;

    public void addPlayer(Player player){
        this.players.add(player);
    }
    
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}