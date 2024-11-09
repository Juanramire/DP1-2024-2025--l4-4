package es.us.dp1.l4_04_24_25.Upstream.match;

import java.util.Optional;

import static org.junit.Assert.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.anyInt;
import org.mockito.Mock;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import es.us.dp1.l4_04_24_25.Upstream.exceptions.ResourceNotFoundException;
import es.us.dp1.l4_04_24_25.Upstream.player.PlayerRepository;
import es.us.dp1.l4_04_24_25.Upstream.user.User;


@ExtendWith(MockitoExtension.class)
public class MatchTest {

    //Lo que necesita el matchService
    @Mock
    private MatchRepository matchRepository;

    @Mock
    private PlayerRepository playerRepository;

    private MatchService matchService;

    @BeforeEach
    public void setUp (){
        matchService = new MatchService(matchRepository, playerRepository);
    }

    @Test
    public void MatchIdNotExists(){
        when(matchRepository.findById(anyInt())).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> matchService.addPlayerToMatch(5, mock(User.class)));
    }

    @Test
    public void PlayerByMatchIdNotFound(){
        

    }




    

    
}
