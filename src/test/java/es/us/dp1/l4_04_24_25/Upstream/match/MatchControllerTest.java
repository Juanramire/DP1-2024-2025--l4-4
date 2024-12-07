package es.us.dp1.l4_04_24_25.Upstream.match;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import es.us.dp1.l4_04_24_25.Upstream.board.BoardService;
import es.us.dp1.l4_04_24_25.Upstream.exceptions.ResourceNotFoundException;
import es.us.dp1.l4_04_24_25.Upstream.player.Player;
import es.us.dp1.l4_04_24_25.Upstream.player.PlayerService;
import es.us.dp1.l4_04_24_25.Upstream.salmon.SalmonService;
import es.us.dp1.l4_04_24_25.Upstream.tile.TileService;
import es.us.dp1.l4_04_24_25.Upstream.tileStack.TileStackService;
import es.us.dp1.l4_04_24_25.Upstream.user.User;
import es.us.dp1.l4_04_24_25.Upstream.user.UserService;

@ExtendWith(MockitoExtension.class)
public class MatchControllerTest {

    @Mock
    private MatchService matchService;

    @Mock
    private UserService userService;

    @Mock
    private BoardService boardService;

    @Mock
    private PlayerService playerService;

    @Mock
    private TileService tileService;

    @Mock
    private TileStackService tileStackService;

    @Mock
    private SalmonService salmonService;

    @InjectMocks
    private MatchController matchController;

    @Test
    public void testGetAllMatches() {
        Match match1 = new Match();
        Match match2 = new Match();
        when(matchService.getAllMatches()).thenReturn(Arrays.asList(match1, match2));

        List<Match> matches = matchController.getAllMatches(null, null);

        assertEquals(2, matches.size());
        verify(matchService, times(1)).getAllMatches();
    }

    @Test
    public void testGetMatchById() {
        Match match = new Match();
        when(matchService.getMatchById(1)).thenReturn(Optional.of(match));

        Match result = matchController.getMatchById(1);

        assertEquals(match, result);
        verify(matchService, times(1)).getMatchById(1);
    }

    @Test
    public void testGetMatchById_NotFound() {
        when(matchService.getMatchById(1)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            matchController.getMatchById(1);
        });
    }

    /*  @Test
        public void testCreateMatch() {
            Match match = new Match();
            User user = new User();
            when(userService.findCurrentUser()).thenReturn(user);
            when(matchService.save(match)).thenReturn(match);

            ResponseEntity<Match> response = matchController.createMatch(match);

            assertEquals(201, response.getStatusCodeValue());
            assertEquals(match, response.getBody());
            verify(userService, times(1)).findCurrentUser();
            verify(matchService, times(1)).save(match);
        } */
    @Test
    public void testUpdateMatch() {
        Match match = new Match();
        Match existingMatch = new Match();
        when(matchService.getMatchById(1)).thenReturn(Optional.of(existingMatch));

        ResponseEntity<Void> response = matchController.updateMatch(match, 1);

        assertEquals(204, response.getStatusCodeValue());
        verify(matchService, times(1)).getMatchById(1);
        verify(matchService, times(1)).save(existingMatch);
    }

    @Test
    public void testUpdateMatch_NotFound() {
        Match match = new Match();
        when(matchService.getMatchById(1)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            matchController.updateMatch(match, 1);
        });
    }

    /*  @Test
        public void testDeleteMatch() {
            Match match = new Match();
            when(matchService.getMatchById(1)).thenReturn(Optional.of(match));

            ResponseEntity<Void> response = matchController.deleteMatch(1);

            assertEquals(204, response.getStatusCodeValue());
            verify(matchService, times(1)).delete(1);
        }
     */
    @Test
    public void testJoinMatch() {
        User user = new User();
        when(userService.findCurrentUser()).thenReturn(user);
        when(matchService.findPlayersByMatchId(1)).thenReturn(Arrays.asList(new Player()));

        ResponseEntity<String> response = matchController.joinMatch(1);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals("Player joined the match successfully.", response.getBody());
        verify(userService, times(1)).findCurrentUser();
        verify(matchService, times(1)).addPlayerToMatch(1, user, 1);
    }

    @Test
    public void testGetPlayersByMatchId() {
        Player player1 = new Player();
        Player player2 = new Player();
        when(matchService.findPlayersByMatchId(1)).thenReturn(Arrays.asList(player1, player2));

        ResponseEntity<List<Player>> response = matchController.getPlayersByMatchId(1);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(2, response.getBody().size());
        verify(matchService, times(1)).findPlayersByMatchId(1);
    }

    @Test
    public void testGetMatchStatus() {
        when(matchService.getMatchStatus(1)).thenReturn(true);

        Boolean status = matchController.getMatchStatus(1);

        assertTrue(status);
        verify(matchService, times(1)).getMatchStatus(1);
    }
}
