package es.us.dp1.l4_04_24_25.your_game_name.statistics;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

public interface  StatisticsRepository extends CrudRepository<Statistics, Integer> {
    List<Statistics> findAll();
    List<Statistics> findByName (String name);
    
}
