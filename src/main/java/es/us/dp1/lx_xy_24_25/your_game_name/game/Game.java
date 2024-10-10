package es.us.dp1.lx_xy_24_25.your_game_name.game;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import es.us.dp1.lx_xy_24_25.your_game_name.model.BaseEntity;
import es.us.dp1.lx_xy_24_25.your_game_name.jugador.Jugador; //Por crear
import lombok.Getter;
import lombok.Setter;

//Clase game, necesaria para crear una partida, esta en nuestro diagrama de diseño

@Getter //Genera los getter
@Setter //Genera los setter
@Entity //Declaras que es una entidad 
@Table(name = "appgames")

/*La anotación @Table(name = "appusers") en una clase de entidad de 
Spring Data JPA se utiliza para especificar el nombre de la tabla en la base de datos a la que se mapeará la entidad. */

// BaseEntity para heredar atributos comunes como id...
public class Game extends BaseEntity {
    @OneToMany(mappedBy = "game") //la asociacion que tienen game y jugador.
    @JoinColumn(name = "creator_id")
    private Jugador jugador;

}
