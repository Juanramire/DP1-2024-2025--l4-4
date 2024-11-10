package es.us.dp1.l4_04_24_25.Upstream.player;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.anyInt;
import org.mockito.Mock;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import es.us.dp1.l4_04_24_25.Upstream.exceptions.ResourceNotFoundException;

@ExtendWith(MockitoExtension.class)
public class PlayerTest {

    @Mock
    private PlayerRepository playerRepository;

    private PlayerService playerService;

    @BeforeEach
    public void setUp (){
        playerService = new PlayerService(playerRepository);
    }

    @Test
    public void NotGetPlayerById(){
        Player player = mock(Player.class);
        when(playerRepository.findById(anyInt())).thenReturn(Optional.of(player));
        assertThrows(ResourceNotFoundException.class, () -> playerService.getPlayerById(5));
    } 
    
}
