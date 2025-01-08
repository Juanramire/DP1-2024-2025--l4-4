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
    @NotBlank
    private String description;
    @NotBlank
    private Integer matchesPlayed;
    @NotBlank
    private Integer matchesWon;
    @NotBlank
    private Integer matchesLost;
    @NotBlank
    private Integer points;

    @JsonIgnore
    @OneToOne(mappedBy = "statistics")
    private User user;
}
