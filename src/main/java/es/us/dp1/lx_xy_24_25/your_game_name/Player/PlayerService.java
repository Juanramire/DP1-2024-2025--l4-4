package es.us.dp1.lx_xy_24_25.your_game_name.Player;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class PlayerService {
    private PlayerRepository playerRepository;
    @Autowired
    public PlayerService(PlayerRepository playerRepository){
        this.playerRepository = playerRepository;
    }

    @Transactional(readOnly=true)
    public List<Player> getAllPlayers(){
        return playerRepository.findAll();
    }

    @Transactional
    public Player save(Player p){
        return playerRepository.save(p);
    }

    @Transactional(readOnly = true)
    public Optional<Player> getPlayerById(Integer id){
        return playerRepository.findById(id);
    }
}
