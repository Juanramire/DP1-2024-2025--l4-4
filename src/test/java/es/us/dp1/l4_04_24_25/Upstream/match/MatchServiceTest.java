package es.us.dp1.l4_04_24_25.Upstream.match;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import es.us.dp1.l4_04_24_25.Upstream.board.Board;
import es.us.dp1.l4_04_24_25.Upstream.board.BoardRepository;
import es.us.dp1.l4_04_24_25.Upstream.exceptions.ResourceNotFoundException;
import es.us.dp1.l4_04_24_25.Upstream.player.Player;
import es.us.dp1.l4_04_24_25.Upstream.player.PlayerRepository;
import es.us.dp1.l4_04_24_25.Upstream.user.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

class MatchServiceTest {

    @Mock
    private MatchRepository matchRepository;

    @Mock
    private PlayerRepository playerRepository;

    @Mock
    private BoardRepository boardRepository;

    @InjectMocks
    private MatchService matchService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }
    @InjectMocks
    private Match match;

    @BeforeEach
    void setUp1() {
        MockitoAnnotations.openMocks(this);
        match = new Match();
        match.setPlayers(new ArrayList<>());
    }
    @Test
    void testGetAllMatches() {
        // Arrange
        Match match1 = new Match();
        Match match2 = new Match();
        when(matchRepository.findAll()).thenReturn(Arrays.asList(match1, match2));

        // Act
        List<Match> result = matchService.getAllMatches();

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        verify(matchRepository, times(1)).findAll();
    }

    @Test
    void testGetMatchById_Success() {
        // Arrange
        Match match = new Match();
        when(matchRepository.findById(1)).thenReturn(Optional.of(match));

        // Act
        Optional<Match> result = matchService.getMatchById(1);

        // Assert
        assertTrue(result.isPresent());
        assertEquals(match, result.get());
        verify(matchRepository, times(1)).findById(1);
    }

    @Test
    void testGetMatchById_NotFound() {
        // Arrange
        when(matchRepository.findById(1)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(ResourceNotFoundException.class, () -> matchService.getMatchById(1).orElseThrow(() -> new ResourceNotFoundException("Match", "id", 1)));
        verify(matchRepository, times(1)).findById(1);
    }

    @Test
    void testGetMatchByName() {
        // Arrange
        Match match = new Match();
        when(matchRepository.findByName("Test Match")).thenReturn(match);

        // Act
        Match result = matchService.getMatchByName("Test Match");

        // Assert
        assertNotNull(result);
        assertEquals(match, result);
        verify(matchRepository, times(1)).findByName("Test Match");
    }

    @Test
    void testSaveMatch() {
        // Arrange
        Match match = new Match();
        when(matchRepository.save(match)).thenReturn(match);

        // Act
        Match result = matchService.save(match);

        // Assert
        assertNotNull(result);
        assertEquals(match, result);
        verify(matchRepository, times(1)).save(match);
    }

    @Test
    void testDeleteMatch() {
        // Act
        matchService.delete(1);

        // Assert
        verify(matchRepository, times(1)).deleteById(1);
    }

    @Test
    void testAddPlayerToMatch_Success() {
        // Arrange
        Match match = new Match();
        match.setNumberOfPlayers(2);
        match.setPlayers(Arrays.asList(new Player()));

        User user = new User();
        when(matchRepository.findById(1)).thenReturn(Optional.of(match));

        // Act
        matchService.addPlayerToMatch(1, user, 1);

        // Assert
        verify(playerRepository, times(1)).save(any(Player.class));
    }

    @Test
    void testAddPlayerToMatch_ExceedsLimit() {
        // Arrange
        Match match = new Match();
        match.setNumberOfPlayers(1);
        match.setPlayers(Arrays.asList(new Player()));

        User user = new User();
        when(matchRepository.findById(1)).thenReturn(Optional.of(match));

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> matchService.addPlayerToMatch(1, user, 1));
        verify(playerRepository, never()).save(any(Player.class));
    }

    @Test
    void testFindPlayersByMatchId() {
        // Arrange
        Match match = new Match();
        match.setPlayers(Arrays.asList(new Player(), new Player()));
        when(matchRepository.findById(1)).thenReturn(Optional.of(match));

        // Act
        List<Player> result = matchService.findPlayersByMatchId(1);

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        verify(matchRepository, times(1)).findById(1);
    }

    @Test
    void testGetMatchStatus_True() {
        // Arrange
        when(boardRepository.findBoardByMatchId(1)).thenReturn(Optional.of(new Board()));

        // Act
        Boolean result = matchService.getMatchStatus(1);

        // Assert
        assertTrue(result);
        verify(boardRepository, times(1)).findBoardByMatchId(1);
    }

    @Test
    void testGetMatchStatus_False() {
        // Arrange
        when(boardRepository.findBoardByMatchId(1)).thenReturn(Optional.empty());

        // Act
        Boolean result = matchService.getMatchStatus(1);

        // Assert
        assertFalse(result);
        verify(boardRepository, times(1)).findBoardByMatchId(1);
    }

    @Test
    void testAddPlayer() {
        // Arrange
        Player player = new Player();

        // Act
        match.addPlayer(player);

        // Assert
        assertNotNull(match.getPlayers());
        assertEquals(1, match.getPlayers().size());
        assertTrue(match.getPlayers().contains(player));
    }
}
