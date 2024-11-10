package es.us.dp1.l4_04_24_25.Upstream.salmon;

import com.fasterxml.jackson.annotation.JsonIgnore;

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

    private int x;

    private int y;  

    public Salmon(int x , int y){
        this.x = x;
        this.y = y;
    }
       // Constructor sin parámetros (necesario para JPA)
       public Salmon() {}

    @Enumerated(EnumType.STRING)
    private SalmonState state;


    /* @JsonIgnore
    private Tile tile; */
} 


