package es.us.dp1.l4_04_24_25.your_game_name.player;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import es.us.dp1.l4_04_24_25.your_game_name.exceptions.ResourceNotFoundException;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v1/players")
@Tag(name = "Players", description = "API for the management of Matches")
@SecurityRequirement(name = "bearerAuth")
public class PlayerController {
    
    
    private PlayerService playerService;

    public PlayerController(PlayerService playerService){
        this.playerService = playerService;
    }

    @GetMapping()
    public List<Player> getAllPlayers(){
        return playerService.getAllPlayers();
    
    }

     @GetMapping("/{id}")
    public Player getPlayerById(@PathVariable("id")Integer id){
        Optional<Player> m= playerService.getPlayerById(id);
        if(!m.isPresent())
            throw new ResourceNotFoundException("Player", "id", id);
        return m.get();
    }
    
}
