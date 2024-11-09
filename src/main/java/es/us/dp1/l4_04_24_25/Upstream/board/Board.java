package es.us.dp1.l4_04_24_25.Upstream.board;

import java.util.List;

import es.us.dp1.l4_04_24_25.Upstream.model.BaseEntity;
import es.us.dp1.l4_04_24_25.Upstream.player.Player;
import es.us.dp1.l4_04_24_25.Upstream.tile.Tile;
import es.us.dp1.l4_04_24_25.Upstream.tileStack.TileStack;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@EqualsAndHashCode(of = "id")
public class Board extends BaseEntity {

    @OneToMany
    @JoinColumn(name = "board_id")
    private List<Player> players;

    @OneToOne
    private TileStack tileStack;

    @OneToMany
    @JoinColumn(name = "board_id")
    private List<Tile> tile;

    //¿UN BOARD ESTÁ EN UN MATCH?
}
