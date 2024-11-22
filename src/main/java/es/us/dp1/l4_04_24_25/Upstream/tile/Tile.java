package es.us.dp1.l4_04_24_25.Upstream.tile;

import java.util.ArrayList;
import java.util.List;

import es.us.dp1.l4_04_24_25.Upstream.board.Board;
import es.us.dp1.l4_04_24_25.Upstream.model.BaseEntity;
import es.us.dp1.l4_04_24_25.Upstream.salmon.Salmon;
import es.us.dp1.l4_04_24_25.Upstream.tileStack.TileStack;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Tile extends BaseEntity {

    @NotNull
    @Enumerated(EnumType.STRING)
    private TileType type;

    @NotNull
    @PositiveOrZero
    Integer capacity;

    private String image;

    @ManyToOne
    @JoinColumn(name = "tileStack_id")
    private TileStack tileStack;

    @ManyToOne
    @JoinColumn(name = "board_id")
    private Board board;

    

    private int x;

    private int y;

    public Tile(int x , int y){
        this.x = x;
        this.y = y;
    }

    // Constructor sin parámetros (necesario para JPA)
    public Tile() {}

    @OneToMany
    @JoinColumn(name = "salmon_id")
    private List<Salmon> salmons = new ArrayList<>();

    public void addSalmon(Salmon salmon){
        this.salmons.add(salmon);
    }
}
