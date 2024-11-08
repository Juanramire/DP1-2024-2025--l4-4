package es.us.dp1.l4_04_24_25.Upstream.tile;

import java.util.List;

import es.us.dp1.l4_04_24_25.Upstream.model.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Tile extends BaseEntity {
/*
    @NotNull
    TileType type;
    @NotNull
    @PositiveOrZero
    Integer capacity;
    @NotNull
    Integer location;

    // Thread thread;
    // No esta implementado
    @OneToMany(mappedBy = "tile", cascade = CascadeType.ALL, orphanRemoval = true)
    List<Salmon> salmon = new ArrayList<>(); */

}
