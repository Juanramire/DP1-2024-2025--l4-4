package es.us.dp1.l4_04_24_25.Upstream.board;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import es.us.dp1.l4_04_24_25.Upstream.chat.ChatService;
import es.us.dp1.l4_04_24_25.Upstream.chat.Message;
import es.us.dp1.l4_04_24_25.Upstream.exceptions.ResourceNotFoundException;
import es.us.dp1.l4_04_24_25.Upstream.match.Match;
import es.us.dp1.l4_04_24_25.Upstream.match.MatchService;
import es.us.dp1.l4_04_24_25.Upstream.match.MatchStatus;
import es.us.dp1.l4_04_24_25.Upstream.player.Colour;
import es.us.dp1.l4_04_24_25.Upstream.player.Player;
import es.us.dp1.l4_04_24_25.Upstream.tile.TileService;
import es.us.dp1.l4_04_24_25.Upstream.user.User;
import es.us.dp1.l4_04_24_25.Upstream.user.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import java.util.*;

class BoardControllerTest {

    @Mock
    private BoardService boardService;

    @Mock
    private MatchService matchService;

    @Mock
    private TileService tileService;

    @Mock
    private ChatService chatService;

    @Mock
    private UserService userService;

    @InjectMocks
    private BoardController boardController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllBoards() {
        // Arrange
        List<Board> boards = List.of(new Board(), new Board());
        when(boardService.getAllBoards()).thenReturn(boards);

        // Act
        List<Board> result = boardController.getAllBoards();

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        verify(boardService, times(1)).getAllBoards();
    }

    @Test
    void testGetBoardById_ValidId() {
        // Arrange
        Board board = new Board();
        board.setId(1);
        when(boardService.getBoardById(1)).thenReturn(Optional.of(board));

        // Act
        Board result = boardController.getBoardById(1);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.getId());
        verify(boardService, times(1)).getBoardById(1);
    }

    @Test
    void testGetBoardById_InvalidId() {
        // Arrange
        when(boardService.getBoardById(1)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(ResourceNotFoundException.class, () -> boardController.getBoardById(1));
        verify(boardService, times(1)).getBoardById(1);
    }

    @Test
    void testCreateBoard_InvalidMatch() {
        // Arrange
        when(matchService.getMatchById(1)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(ResourceNotFoundException.class, () -> boardController.createBoard(1));
        verify(matchService, times(1)).getMatchById(1);
    }

    @Test
    void testDeleteBoard() {
        // Arrange
        Board board = new Board();
        board.setId(1);
        when(boardService.getBoardById(1)).thenReturn(Optional.of(board));

        // Act
        ResponseEntity<Void> response = boardController.deleteBoard(1);

        // Assert
        assertNotNull(response);
        assertEquals(204, response.getStatusCodeValue());
        verify(boardService, times(1)).delete(1);
    }

    @Test
    void testDeleteBoard_InvalidId() {
        // Arrange
        when(boardService.getBoardById(1)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(ResourceNotFoundException.class, () -> boardController.deleteBoard(1));
        verify(boardService, times(0)).delete(anyInt());
    }

    @Test
    void testSendMessageToChat_InvalidBoard() {
        // Arrange
        when(boardService.getBoardById(1)).thenReturn(Optional.empty());

        // Act
        ResponseEntity<?> response = boardController.sendMessageToChat(1, "Test Message");

        // Assert
        assertNotNull(response);
        assertEquals(404, response.getStatusCodeValue());
    }

    @Test
    void testGetTileCountByBoardId() {
        // Arrange
        Board board = new Board();
        board.setId(1);
        board.setTileCount(42);
        when(boardService.getBoardById(1)).thenReturn(Optional.of(board));

        // Act
        int result = boardController.getTileCountByBoardId(1);

        // Assert
        assertEquals(42, result);
        verify(boardService, times(1)).getBoardById(1);
    }
}