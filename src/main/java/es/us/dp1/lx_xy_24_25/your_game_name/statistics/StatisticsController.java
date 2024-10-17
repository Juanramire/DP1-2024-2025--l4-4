package es.us.dp1.lx_xy_24_25.your_game_name.statistics;

import java.io.FileReader;
import java.io.IOException;
import java.util.List;

import org.apache.maven.model.io.xpp3.MavenXpp3Reader;
import org.codehaus.plexus.util.xml.pull.XmlPullParserException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ch.qos.logback.core.model.Model;
import es.us.dp1.lx_xy_24_25.your_game_name.model.Person;

@RestController
@RequestMapping("/api/v1/statistics")

public class StatisticsController {
    List<Statistics> statistics;

     @GetMapping
    public List<Statistics> getStatistics(){
        if(statistics==null)
            loadStatistics();
        return statistics;        
    }

    private void loadStatistics(){
        MavenXpp3Reader reader = new MavenXpp3Reader();
        try{
            Model model = reader.read(new FileReader("pom.xml"));
            Person  p = null;
            statistics = model.getStatistics();
        } catch (IOException | XmlPullParserException e){
            e.printStackTrace();
        }
    }

    
}
