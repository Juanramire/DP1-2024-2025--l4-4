package es.us.dp1.l4_04_24_25.Upstream.friends;

import java.util.List;

import es.us.dp1.l4_04_24_25.Upstream.model.BaseEntity;
import es.us.dp1.l4_04_24_25.Upstream.player.Player;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Friend extends BaseEntity{

    private String name;

    @ManyToMany
    private List<Player> friends;
    
}
