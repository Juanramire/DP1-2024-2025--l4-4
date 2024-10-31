package es.us.dp1.l4_04_24_25.your_game_name.player;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;

import es.us.dp1.l4_04_24_25.your_game_name.match.Match;
import es.us.dp1.l4_04_24_25.your_game_name.model.BaseEntity;
import es.us.dp1.l4_04_24_25.your_game_name.model.NamedEntity;
import es.us.dp1.l4_04_24_25.your_game_name.user.User;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@EqualsAndHashCode(of = "id")
public class Player extends BaseEntity{
    private Colour colour;
    private int movement;
    private int points;

    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JsonIgnore
    @JoinColumn(name = "match_id")
    private Match match;
}


