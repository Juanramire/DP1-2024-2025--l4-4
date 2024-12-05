package es.us.dp1.l4_04_24_25.Upstream.tileStack;

import es.us.dp1.l4_04_24_25.Upstream.board.Board;
import es.us.dp1.l4_04_24_25.Upstream.model.BaseEntity;
import es.us.dp1.l4_04_24_25.Upstream.tile.TileType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class TileStack extends BaseEntity{

    @ManyToOne
    @JoinColumn(name = "board_id")
    private Board board;

    private String image;

    @Enumerated(EnumType.STRING)
    private TileType type;

    private Boolean used;

    @Max(360)
    @Min(0)
    private Integer rotation;
}