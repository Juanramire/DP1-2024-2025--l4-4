package es.us.dp1.l4_04_24_25.Upstream.match;

import java.util.List;
import java.util.Optional;

import static org.junit.Assert.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import org.mockito.Mock;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import es.us.dp1.l4_04_24_25.Upstream.board.BoardRepository;
import es.us.dp1.l4_04_24_25.Upstream.exceptions.ResourceNotFoundException;
import es.us.dp1.l4_04_24_25.Upstream.player.Player;
import es.us.dp1.l4_04_24_25.Upstream.player.PlayerRepository;
import es.us.dp1.l4_04_24_25.Upstream.user.User;


@ExtendWith(MockitoExtension.class)
public class MatchServiceTest {

    //Lo que necesita el matchService
    @Mock
    private MatchRepository matchRepository;

    @Mock
    private PlayerRepository playerRepository;

    @Mock
    private BoardRepository boardRepository;

    private MatchService matchService;

    @BeforeEach
    public void setUp (){
        matchService = new MatchService(matchRepository, playerRepository, boardRepository);
    }

    @Test
    public void MatchIdNotExists(){
        when(matchRepository.findById(anyInt())).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> matchService.addPlayerToMatch(5, mock(User.class), 0));
    }

    @Test
    public void findPlayersByMatchId_MatchIdNotExists() {
        // Arrange: Configuramos el repositorio para devolver un Optional vacío cuando se busca el ID del partido.
        when(matchRepository.findById(anyInt())).thenReturn(Optional.empty());

        // Act & Assert: Verificamos que se lanza una excepción ResourceNotFoundException al intentar encontrar jugadores para un match inexistente.
        assertThrows(ResourceNotFoundException.class, () -> matchService.findPlayersByMatchId(5));
    }


    @Test
    public void findPlayersByMatchId_MatchIdExists(){
        Match match = mock(Match.class);
        when(matchRepository.findById(anyInt())).thenReturn(Optional.of(match));
        matchService.findPlayersByMatchId(2);
        verify(match).getPlayers();
    }

    @Test
    public void playerSizeMax (){
        Match match = mock(Match.class);
        when(match.getNumberOfPlayers()).thenReturn(5);
        List<Player> playerlist = mock(List.class);
        when(playerlist.size()).thenReturn(5);
        when(match.getPlayers()).thenReturn(playerlist);
        when(matchRepository.findById(5)).thenReturn(Optional.of(match));
        assertThrows(IllegalArgumentException.class, () -> matchService.addPlayerToMatch(5, mock(User.class), 0));
    }

    @Test
    public void serviceCreated (){
        Match match = mock(Match.class);
        when(match.getNumberOfPlayers()).thenReturn(5);
        List<Player> playerlist = mock(List.class);
        when(playerlist.size()).thenReturn(2);
        when(match.getPlayers()).thenReturn(playerlist);
        when(matchRepository.findById(5)).thenReturn(Optional.of(match));
        matchService.addPlayerToMatch(5, mock(User.class), 0);
        verify(playerRepository).save(any(Player.class));
    }
}
