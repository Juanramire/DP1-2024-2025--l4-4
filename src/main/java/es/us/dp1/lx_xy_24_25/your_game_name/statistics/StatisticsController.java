package es.us.dp1.lx_xy_24_25.your_game_name.statistics;

import java.util.List;

import org.springdoc.core.annotations.ParameterObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/statistics")

public class StatisticsController {

    StatisticsService statisticsService;

    @Autowired
    public StatisticsController (StatisticsService ss){
        this.statisticsService = ss;
    }

    @GetMapping
    public List<Statistics> getAllGames(@ParameterObject() @RequestParam(value="name",required = false) String name){
        return statisticsService.getStatistics();
    }

    
}
