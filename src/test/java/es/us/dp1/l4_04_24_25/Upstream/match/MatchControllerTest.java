package es.us.dp1.l4_04_24_25.Upstream.match;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.*;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import es.us.dp1.l4_04_24_25.Upstream.board.Board;
import es.us.dp1.l4_04_24_25.Upstream.board.BoardService;
import es.us.dp1.l4_04_24_25.Upstream.chat.ChatService;
import es.us.dp1.l4_04_24_25.Upstream.chat.Message;
import es.us.dp1.l4_04_24_25.Upstream.exceptions.ResourceNotFoundException;
import es.us.dp1.l4_04_24_25.Upstream.player.Player;
import es.us.dp1.l4_04_24_25.Upstream.player.PlayerService;
import es.us.dp1.l4_04_24_25.Upstream.salmon.Salmon;
import es.us.dp1.l4_04_24_25.Upstream.salmon.SalmonService;
import es.us.dp1.l4_04_24_25.Upstream.tile.Tile;
import es.us.dp1.l4_04_24_25.Upstream.tile.TileService;
import es.us.dp1.l4_04_24_25.Upstream.tileStack.TileStack;
import es.us.dp1.l4_04_24_25.Upstream.tileStack.TileStackService;
import es.us.dp1.l4_04_24_25.Upstream.user.User;
import es.us.dp1.l4_04_24_25.Upstream.user.UserService;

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

    @Mock
    private ChatService chatService;

    @InjectMocks
    private MatchController matchController;

    private Match match;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        match = new Match();
    }

    @Test
    void testGetAllMatches() {
        Match match1 = new Match();
        Match match2 = new Match();
        List<Match> matches = Arrays.asList(match1, match2);

        when(matchService.getAllMatches()).thenReturn(matches);

        List<Match> result = matchController.getAllMatches(null, null);

        verify(matchService).getAllMatches();
        assert(result.size() == 2);
    }

    @Test
    void testGetMatchById_Success() {
        when(matchService.getMatchById(anyInt())).thenReturn(Optional.of(match));

        Match result = matchController.getMatchById(1);

        verify(matchService).getMatchById(1);
        assert(result.equals(match));
    }

    @Test
    void testGetMatchById_NotFound() {
        when(matchService.getMatchById(anyInt())).thenReturn(Optional.empty());

        try {
            matchController.getMatchById(1);
        } catch (ResourceNotFoundException e) {
            assert(e.getMessage().contains("Match"));
        }

        verify(matchService).getMatchById(1);
    }

    @Test
    void testUpdateMatch_Success() {
        when(matchService.getMatchById(anyInt())).thenReturn(Optional.of(match));
        when(matchService.save(any(Match.class))).thenReturn(match);

        Match updatedMatch = new Match();
        ResponseEntity<Void> response = matchController.updateMatch(updatedMatch, 1);

        verify(matchService).getMatchById(1);
        verify(matchService).save(any(Match.class));
        assert(response.getStatusCode() == HttpStatus.NO_CONTENT);
    }

    @Test
    void testUpdateMatch_NotFound() {
        when(matchService.getMatchById(anyInt())).thenReturn(Optional.empty());

        Match updatedMatch = new Match();
        try {
            matchController.updateMatch(updatedMatch, 1);
        } catch (ResourceNotFoundException e) {
            assert(e.getMessage().contains("Match"));
        }

        verify(matchService).getMatchById(1);
    }

    @Test
    void testJoinMatch_Success() {
        when(matchService.getMatchById(anyInt())).thenReturn(Optional.of(match));
        when(userService.findCurrentUser()).thenReturn(new User());
        when(matchService.findPlayersByMatchId(anyInt())).thenReturn(Arrays.asList(new Player()));

        ResponseEntity<String> response = matchController.joinMatch(1);

        verify(matchService).getMatchById(1);
        verify(userService).findCurrentUser();
        verify(matchService).addPlayerToMatch(anyInt(), any(User.class), anyInt());
        assert(response.getStatusCode() == HttpStatus.OK);
    }

    @Test
    void testJoinMatch_MatchFinished() {
        match.setFinish(java.time.LocalDateTime.ofInstant(new java.util.Date().toInstant(), java.time.ZoneId.systemDefault()));
        when(matchService.getMatchById(anyInt())).thenReturn(Optional.of(match));

        try {
            matchController.joinMatch(1);
        } catch (IllegalStateException e) {
            assert(e.getMessage().contains("Partida ya terminada."));
        }

        verify(matchService).getMatchById(1);
    }

    @Test
    void testJoinMatch_MatchStarted() {
        match.setStart(java.time.LocalDateTime.ofInstant(new java.util.Date().toInstant(), java.time.ZoneId.systemDefault()));
        when(matchService.getMatchById(anyInt())).thenReturn(Optional.of(match));

        try {
            matchController.joinMatch(1);
        } catch (IllegalStateException e) {
            assert(e.getMessage().contains("Partida ya empezada."));
        }

        verify(matchService).getMatchById(1);
    }

    @Test
    void testGetPlayersByMatchId_Success() {
        List<Player> players = Arrays.asList(new Player(), new Player());
        when(matchService.findPlayersByMatchId(anyInt())).thenReturn(players);

        ResponseEntity<List<Player>> response = matchController.getPlayersByMatchId(1);

        verify(matchService).findPlayersByMatchId(1);
        assert(response.getBody().size() == 2);
    }

    @Test
    void testGetMatchStatus_Success() {
        when(matchService.getMatchStatus(anyInt())).thenReturn(true);

        Boolean status = matchController.getMatchStatus(1);

        verify(matchService).getMatchStatus(1);
        assert(status);
    }
}