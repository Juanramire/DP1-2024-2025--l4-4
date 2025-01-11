package es.us.dp1.l4_04_24_25.Upstream.statistics;

import es.us.dp1.l4_04_24_25.Upstream.model.NamedEntity;
import es.us.dp1.l4_04_24_25.Upstream.player.Player;
import es.us.dp1.l4_04_24_25.Upstream.user.User;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Getter
@Setter
@Entity
public class Statistics extends NamedEntity {
    
    private Integer matchesPlayed = 0;
    
    private Integer matchesWon = 0;
    
    private Integer matchesLost = 0;
    
    private Integer points = 0;

    @JsonIgnore
    @OneToOne
    private User user;
}
