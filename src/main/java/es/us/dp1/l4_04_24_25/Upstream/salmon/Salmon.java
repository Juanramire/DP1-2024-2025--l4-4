package es.us.dp1.l4_04_24_25.Upstream.salmon;

import es.us.dp1.l4_04_24_25.Upstream.model.BaseEntity;
import es.us.dp1.l4_04_24_25.Upstream.tile.Tile;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@EqualsAndHashCode(of = "id")
public class Salmon extends BaseEntity {
    private boolean pair;

    @Enumerated(EnumType.STRING)
    private SalmonState state;

    public void swim(Tile s){

    }
    public void jump(Tile j){
        
    }
    /* public void eaten(Tile e){
        
    }*/
} 


