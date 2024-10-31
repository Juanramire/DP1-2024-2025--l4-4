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

    private final MatchRepository matchRepository;
    private final PlayerRepository playerRepository;

    @Autowired
    public MatchService(MatchRepository matchRepository, PlayerRepository playerRepository) {
        this.matchRepository = matchRepository;
        this.playerRepository = playerRepository;
    }

    @Transactional(readOnly = true)
    public List<Match> getAllMatches() {
        return matchRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Match> getMatchById(Integer id) {
        return matchRepository.findById(id);
    }

    @Transactional
    public Match save(Match m) {
        return matchRepository.save(m);
    }

    @Transactional
    public void delete(Integer id) {
        matchRepository.deleteById(id);
    }

    @Transactional
    public void addPlayerToMatch(Integer matchId, User user) {
        Match match = matchRepository.findById(matchId)
            .orElseThrow(() -> new ResourceNotFoundException("Match", "id", matchId));

        // Verificar si el número de jugadores ya alcanzó el límite
        if (match.getPlayers().size() >= match.getNumberOfPlayers()) {
            throw new IllegalArgumentException("Cannot join the match. The maximum number of players has been reached.");
        }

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