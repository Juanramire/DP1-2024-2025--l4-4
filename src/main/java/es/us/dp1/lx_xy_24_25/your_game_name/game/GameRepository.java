package es.us.dp1.lx_xy_24_25.your_game_name.game;

import org.springframework.data.repository.CrudRepository;

// En un futoro añadiremos mas operaciones de momento dejamos las Crud
public interface GameRepository extends CrudRepository<Game,Integer> {

}