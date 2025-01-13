package es.us.dp1.l4_04_24_25.Upstream.board;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import es.us.dp1.l4_04_24_25.Upstream.exceptions.ResourceNotFoundException;
import es.us.dp1.l4_04_24_25.Upstream.match.Match;
import es.us.dp1.l4_04_24_25.Upstream.match.MatchService;
import es.us.dp1.l4_04_24_25.Upstream.match.MatchStatus;
import es.us.dp1.l4_04_24_25.Upstream.player.Colour;
import es.us.dp1.l4_04_24_25.Upstream.player.Player;
import es.us.dp1.l4_04_24_25.Upstream.salmon.Salmon;
import es.us.dp1.l4_04_24_25.Upstream.salmon.SalmonRepository;
import es.us.dp1.l4_04_24_25.Upstream.tile.Tile;
import es.us.dp1.l4_04_24_25.Upstream.tile.TileService;
import es.us.dp1.l4_04_24_25.Upstream.tile.TileType;
import es.us.dp1.l4_04_24_25.Upstream.user.User;
import es.us.dp1.l4_04_24_25.Upstream.statistics.StatisticsService;

class BoardServiceTest {

    @Mock
    private BoardRepository boardRepository;

    @Mock
    private SalmonRepository salmonRepository;

    @Mock
    private MatchService matchService;

    @Mock
    private TileService tileService;

    @Mock
    private StatisticsService statisticsService;

    @InjectMocks
    private BoardService boardService;

    private Board board;
    private Match match;
    private Player player;
    private Salmon salmon;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        board = new Board();
        board.setId(1);
        board.setTileCount(9);

        match = new Match();
        match.setId(1);
        match.setPlayers(new ArrayList<>());
        board.setMatch(match);

        player = new Player();
        player.setColour(Colour.RED);
        player.setPoints(10);
        match.getPlayers().add(player);

        salmon = new Salmon();
        salmon.setPlayer(player);
        salmon.setX(1);
        salmon.setY(2);
        salmon.setPair(true);
    }

    @Test
    void getAllBoards_ShouldReturnAllBoards() {
        List<Board> boards = new ArrayList<>();
        boards.add(board);

        when(boardRepository.findAll()).thenReturn(boards);

        List<Board> result = boardService.getAllBoards();

        assertNotNull(result);
        assertEquals(1, result.size());
        verify(boardRepository, times(1)).findAll();
    }

    @Test
    void getBoardById_ShouldReturnBoard_WhenExists() {
        when(boardRepository.findById(1)).thenReturn(Optional.of(board));

        Optional<Board> result = boardService.getBoardById(1);

        assertTrue(result.isPresent());
        assertEquals(1, result.get().getId());
        verify(boardRepository, times(1)).findById(1);
    }

    @Test
    void getBoardById_ShouldThrowException_WhenNotExists() {
        when(boardRepository.findById(1)).thenReturn(Optional.empty());

        Optional<Board> result = boardService.getBoardById(1);

        assertFalse(result.isPresent());
        verify(boardRepository, times(1)).findById(1);
    }

    @Test
    void save_ShouldSaveBoard() {
        when(boardRepository.save(board)).thenReturn(board);

        Board result = boardService.save(board);

        assertNotNull(result);
        assertEquals(1, result.getId());
        verify(boardRepository, times(1)).save(board);
    }

    @Test
    void delete_ShouldDeleteBoard() {
        doNothing().when(boardRepository).deleteById(1);

        boardService.delete(1);

        verify(boardRepository, times(1)).deleteById(1);
    }

    @Test
    void initializeSalmones_ShouldReturnExistingSalmons() {
        List<Salmon> existingSalmons = new ArrayList<>();
        existingSalmons.add(salmon);

        when(boardRepository.findSalmonsByBoardId(1)).thenReturn(existingSalmons);

        List<Salmon> result = boardService.initializeSalmones(1);

        assertNotNull(result);
        assertEquals(1, result.size());
        verify(boardRepository, times(1)).findSalmonsByBoardId(1);
    }

    @Test
    void initializeSalmones_ShouldThrowException_WhenBoardNotFound() {
        when(boardRepository.findSalmonsByBoardId(1)).thenReturn(new ArrayList<>());
        when(boardRepository.findById(1)).thenReturn(Optional.empty());

        Exception exception = assertThrows(IllegalArgumentException.class, () -> boardService.initializeSalmones(1));

        assertEquals("Tablero no encontrado", exception.getMessage());
        verify(boardRepository, times(1)).findById(1);
    }

    @Test
    void updateTurnoTile_ShouldUpdateTurnoTile() {
        board.setTurnoTile(Colour.RED);
        when(boardRepository.save(board)).thenReturn(board);

        BoardTurnos result = boardService.updateTurnoTile(board);

        assertNotNull(result);
        assertEquals(Colour.GREEN, result.getTurnoTile());
        verify(boardRepository, times(1)).save(board);
    }
}