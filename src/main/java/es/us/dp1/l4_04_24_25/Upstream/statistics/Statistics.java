package es.us.dp1.l4_04_24_25.Upstream.statistics;

import es.us.dp1.l4_04_24_25.Upstream.model.NamedEntity;
import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
@Entity
public class Statistics extends NamedEntity{
    @NotBlank
    private String description;
    @NotBlank
    private Integer matchesPlayed;
    @NotBlank
    private Integer matchesWon;
    @NotBlank
    private Integer matchesLost;

    
}
