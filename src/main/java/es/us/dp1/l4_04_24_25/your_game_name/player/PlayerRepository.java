package es.us.dp1.l4_04_24_25.your_game_name.player;
import java.util.List;

import org.springframework.data.repository.CrudRepository;

public interface PlayerRepository extends CrudRepository<Player, Integer> {
    List<Player> findAll();
}
