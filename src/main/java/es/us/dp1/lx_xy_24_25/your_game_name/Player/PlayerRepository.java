package es.us.dp1.lx_xy_24_25.your_game_name.Player;
import java.util.List;

import org.springframework.data.repository.CrudRepository;

public interface PlayerRepository extends CrudRepository<Player, Integer> {
    List<Player> findAll();
    List<Player> findByName(String name);
}
