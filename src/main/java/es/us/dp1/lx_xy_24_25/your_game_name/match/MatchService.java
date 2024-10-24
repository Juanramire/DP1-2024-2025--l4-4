package es.us.dp1.lx_xy_24_25.your_game_name.match;

import java.util.List;
import java.util.Optional;
import es.us.dp1.lx_xy_24_25.your_game_name.Player.PlayerRepository;
import es.us.dp1.lx_xy_24_25.your_game_name.Player.Player;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MatchService {

    MatchRepository matchRepository;
    PlayerRepository playerRepository;

    @Autowired
    public MatchService(MatchRepository mr){
        this.matchRepository = mr;
    }
    

    @Transactional(readOnly=true)
    public List<Match> getAllMatchs(){
    return matchRepository.findAll();
    }

    @Transactional(readOnly=true)
    public List<Match> getMatchesByName(String namepatterm){
        return matchRepository.findAll();
    }

    

    @Transactional(readOnly=true)
    public List<Match> getRunningMatches(){
        return matchRepository.findAll();
    }

    @Transactional
    public Match save(Match m) {
        matchRepository.save(m);
        return m;
    }

    @Transactional(readOnly=true)
    public Optional<Match> getMatchById(Integer id) {
        return matchRepository.findById(id);
    }

    @Transactional
    public void delete(Integer id) {
        matchRepository.deleteById(id);
    }

    @Transactional
    public Match joinMatch(int matchId, int platerId){
        Match match = matchRepository.findById(matchId)
        .orElseThrow(() -> new RuntimeException("Juego no encontrado"));
        
        Player player = playerRepository.findById(platerId)
        .orElseThrow(() -> new RuntimeException("Jugador no encontrado"));

        match.addPlayer(player);
        
        return matchRepository.save(match);

    }


}