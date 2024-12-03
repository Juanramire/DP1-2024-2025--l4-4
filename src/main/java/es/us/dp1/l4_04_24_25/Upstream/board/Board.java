package es.us.dp1.l4_04_24_25.Upstream.board;

import com.fasterxml.jackson.annotation.JsonIgnore;

import es.us.dp1.l4_04_24_25.Upstream.match.Match;
import es.us.dp1.l4_04_24_25.Upstream.model.BaseEntity;

import es.us.dp1.l4_04_24_25.Upstream.tileStack.TileStack;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@EqualsAndHashCode(of = "id")
public class Board extends BaseEntity {
    @OneToOne
    @JoinColumn(name = "match_id")
    private Match match;

    @NotNull
    @Min(0)
    private int turno;

    @JsonIgnore
    @OneToOne
    private TileStack tileStack;

    @NotNull
    @Min(0)
    private int tileCount; // Nuevo campo para rastrear el conteo de losetas

   
}