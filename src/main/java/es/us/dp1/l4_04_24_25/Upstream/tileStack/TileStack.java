package es.us.dp1.l4_04_24_25.Upstream.tileStack;

import java.util.List;

import es.us.dp1.l4_04_24_25.Upstream.board.Board;
import es.us.dp1.l4_04_24_25.Upstream.model.BaseEntity;
import es.us.dp1.l4_04_24_25.Upstream.tile.Tile;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class TileStack extends BaseEntity{
    @OneToMany
    @JoinColumn(name = "tileStack_id")
    private List<Tile> tiles;

    @OneToOne
    @JoinColumn(name = "board_id")
    private Board board;
}
