package es.us.dp1.l4_04_24_25.your_game_name.match;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.us.dp1.l4_04_24_25.your_game_name.exceptions.ResourceNotFoundException;
import es.us.dp1.l4_04_24_25.your_game_name.player.Player;
import es.us.dp1.l4_04_24_25.your_game_name.player.PlayerRepository;
import es.us.dp1.l4_04_24_25.your_game_name.user.User;

@Service
public class MatchService {

    MatchRepository matchRepository;
    PlayerRepository playerRepository;

    @Autowired
    public MatchService(MatchRepository matchRepository, PlayerRepository playerRepository) {
        this.matchRepository = matchRepository;
        this.playerRepository = playerRepository;
    }
    

    @Transactional(readOnly=true)
    public List<Match> getAllMatches(){
    return matchRepository.findAll();
    }

    @Transactional(readOnly=true)
    public Optional<Match> getMatchById(Integer id) {
        return matchRepository.findById(id);
    }

    //No se esta usando
    // @Transactional(readOnly=true)
    // public List<Match> getMatchesByName(String name){
    //     return matchRepository.findAll();
    // }

    
    //No se esta usando
    // @Transactional(readOnly=true)
    // public List<Match> getRunningMatches(){
    //     return matchRepository.findAll();
    // }

    @Transactional
    public Match save(Match m) {
        matchRepository.save(m);
        return m;
    }

    @Transactional
    public void delete(Integer id) {
        matchRepository.deleteById(id);
    }

    @Transactional
    public void addPlayerToMatch(Integer matchId, User user) {
        Match match = matchRepository.findById(matchId)
            .orElseThrow(() -> new ResourceNotFoundException("Match", "id", matchId));

        Player player = new Player();
        player.setUser(user);
        player.setMatch(match);
        
        playerRepository.save(player);
    }

    @Transactional(readOnly = true)
    public List<Player> findPlayersByMatchId(Integer matchId) {
        Match match = matchRepository.findById(matchId)
            .orElseThrow(() -> new ResourceNotFoundException("Match", "id", matchId));
        return match.getPlayers();
    }
}