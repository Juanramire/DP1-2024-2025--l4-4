package es.us.dp1.l4_04_24_25.Upstream.tileStack;

import java.util.List;

import es.us.dp1.l4_04_24_25.Upstream.model.BaseEntity;
import es.us.dp1.l4_04_24_25.Upstream.tile.Tile;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class TileStack extends BaseEntity{
    @OneToMany
    private List<Tile> tiles;
}
