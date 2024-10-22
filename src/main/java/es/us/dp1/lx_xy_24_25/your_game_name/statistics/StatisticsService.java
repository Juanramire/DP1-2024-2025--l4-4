package es.us.dp1.lx_xy_24_25.your_game_name.statistics;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StatisticsService {

    StatisticsRepository statisticsRepository;

    @Autowired
    public StatisticsService (StatisticsRepository sr){
        this.statisticsRepository = sr;
    }

    @Transactional(readOnly = true) 
    List<Statistics> getStatistics(){
        return statisticsRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Statistics getStatisticsByName(String name){
        //Porque tengo que castearlo con Statistics?
        return (Statistics) statisticsRepository.findByName(name);
    }

    
}
