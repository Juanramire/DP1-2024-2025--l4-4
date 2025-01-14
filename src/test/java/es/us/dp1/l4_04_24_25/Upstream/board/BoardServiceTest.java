package es.us.dp1.l4_04_24_25.Upstream.board;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Assertions;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;

import es.us.dp1.l4_04_24_25.Upstream.exceptions.ResourceNotFoundException;
import es.us.dp1.l4_04_24_25.Upstream.match.Match;
import es.us.dp1.l4_04_24_25.Upstream.match.MatchService;
import es.us.dp1.l4_04_24_25.Upstream.player.Colour;
import es.us.dp1.l4_04_24_25.Upstream.player.Player;
import es.us.dp1.l4_04_24_25.Upstream.salmon.Salmon;
import es.us.dp1.l4_04_24_25.Upstream.salmon.SalmonRepository;
import es.us.dp1.l4_04_24_25.Upstream.statistics.StatisticsService;
import es.us.dp1.l4_04_24_25.Upstream.tile.TileService;
import es.us.dp1.l4_04_24_25.Upstream.user.User;
import es.us.dp1.l4_04_24_25.Upstream.user.UserService;

@ExtendWith(MockitoExtension.class)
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

    @Mock
    private UserService userService;
    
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
    void getAllBoards() {
        List<Board> boards = new ArrayList<>();
        boards.add(board);

        when(boardRepository.findAll()).thenReturn(boards);

        List<Board> result = boardService.getAllBoards();

        assertNotNull(result);
        assertEquals(1, result.size());
        verify(boardRepository, times(1)).findAll();
    }

    @Test
    void getBoardById_WhenExists() {
        when(boardRepository.findById(1)).thenReturn(Optional.of(board));

        Optional<Board> result = boardService.getBoardById(1);

        assertTrue(result.isPresent());
        assertEquals(1, result.get().getId());
        verify(boardRepository, times(1)).findById(1);
    }

    @Test
    void getBoardById_WhenNotExists() {
        when(boardRepository.findById(1)).thenReturn(Optional.empty());

        Optional<Board> result = boardService.getBoardById(1);

        assertFalse(result.isPresent());
        verify(boardRepository, times(1)).findById(1);
    }

    @Test
    void saveBoard() {
        when(boardRepository.save(board)).thenReturn(board);

        Board result = boardService.save(board);

        assertNotNull(result);
        assertEquals(1, result.getId());
        verify(boardRepository, times(1)).save(board);
    }

    @Test
    void deleteBoard() {
        doNothing().when(boardRepository).deleteById(1);

        boardService.delete(1);

        verify(boardRepository, times(1)).deleteById(1);
    }

    @Test
    void initializeSalmones() {
        List<Salmon> existingSalmons = new ArrayList<>();
        existingSalmons.add(salmon);

        when(boardRepository.findSalmonsByBoardId(1)).thenReturn(existingSalmons);

        List<Salmon> result = boardService.initializeSalmones(1);

        assertNotNull(result);
        assertEquals(1, result.size());
        verify(boardRepository, times(1)).findSalmonsByBoardId(1);
    }

    @Test
    void initializeSalmones_WhenBoardNotFound() {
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

    @Test
    void getFriendsBoards() {
        // Arrange
        User currentUser = new User();
        currentUser.setId(1);
        
        List<Board> mockBoards = new ArrayList<>();
        Board board1 = new Board();
        board1.setId(101);
        

        Board board2 = new Board();
        board2.setId(102);
        

        mockBoards.add(board1);
        mockBoards.add(board2);

        // Mocking dependencies
        Mockito.when(userService.findCurrentUser()).thenReturn(currentUser);
        Mockito.when(boardRepository.findBoardsByUserFriends(currentUser)).thenReturn(mockBoards);

        // Act
        List<Board> result = boardService.getFriendsBoards();

        // Assert
        Assertions.assertNotNull(result);
        Assertions.assertEquals(2, result.size());
      

        Mockito.verify(userService).findCurrentUser();
        Mockito.verify(boardRepository).findBoardsByUserFriends(currentUser);
    }

     @Test
    void validateTilePlacement_WhenBoardDoesNotExist() {
        // Arrange
        Integer boardId = 1;
        Mockito.when(boardRepository.findById(boardId)).thenReturn(Optional.empty());

        // Act & Assert
        ResourceNotFoundException exception = Assertions.assertThrows(
            ResourceNotFoundException.class,
            () -> boardService.validateTilePlacement(boardId, 3, 1)
        );

        Mockito.verify(boardRepository).findById(boardId);
    }

    @Test
    void validateTilePlacement_WhenXDoesNotMatchSetIndex() {
        // Arrange
        Integer boardId = 1;
        Board board = new Board();
        board.setId(boardId);
        board.setTileCount(6);

        Mockito.when(boardRepository.findById(boardId)).thenReturn(Optional.of(board));

        // Act & Assert
        IllegalArgumentException exception = Assertions.assertThrows(
            IllegalArgumentException.class,
            () -> boardService.validateTilePlacement(boardId, 2, 1) // x != setIndex
        );

        Assertions.assertEquals("Quedan posiciones por rellenar con losetas", exception.getMessage());
        Mockito.verify(boardRepository).findById(boardId);
    }

    @Test
    void validateTilePlacement() {
        // Arrange
        Integer boardId = 1;
        Board board = new Board();
        board.setId(boardId);
        board.setTileCount(6);

        Mockito.when(boardRepository.findById(boardId)).thenReturn(Optional.of(board));

        // Act & Assert
        Assertions.assertDoesNotThrow(() -> boardService.validateTilePlacement(boardId, 4, 1)); // x == setIndex
        Mockito.verify(boardRepository).findById(boardId);
    }
}