package es.us.dp1.l4_04_24_25.Upstream.board;

import static org.junit.jupiter.api.Assertions.*;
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

import es.us.dp1.l4_04_24_25.Upstream.chat.ChatService;
import es.us.dp1.l4_04_24_25.Upstream.chat.Message;
import es.us.dp1.l4_04_24_25.Upstream.exceptions.ResourceNotFoundException;
import es.us.dp1.l4_04_24_25.Upstream.match.Match;
import es.us.dp1.l4_04_24_25.Upstream.match.MatchService;
import es.us.dp1.l4_04_24_25.Upstream.player.Colour;
import es.us.dp1.l4_04_24_25.Upstream.player.Player;
import es.us.dp1.l4_04_24_25.Upstream.salmon.Salmon;
import es.us.dp1.l4_04_24_25.Upstream.tile.TileService;
import es.us.dp1.l4_04_24_25.Upstream.user.User;
import es.us.dp1.l4_04_24_25.Upstream.user.UserService;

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
        Board board1 = new Board();
        Board board2 = new Board();
        when(boardService.getAllBoards()).thenReturn(Arrays.asList(board1, board2));

        List<Board> boards = boardController.getAllBoards();

        assertEquals(2, boards.size());
        verify(boardService, times(1)).getAllBoards();
    }

    @Test
    void testGetBoardById() {
        Board board = new Board();
        when(boardService.getBoardById(1)).thenReturn(Optional.of(board));

        Board foundBoard = boardController.getBoardById(1);

        assertEquals(board, foundBoard);
        verify(boardService, times(1)).getBoardById(1);
    }

    @Test
    void testGetBoardById_NotFound() {
        when(boardService.getBoardById(1)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> boardController.getBoardById(1));
        verify(boardService, times(1)).getBoardById(1);
    }

    @Test
    void testUpdateBoard() {
        Board board = new Board();
        when(boardService.getBoardById(1)).thenReturn(Optional.of(board));
        when(boardService.save(any(Board.class))).thenReturn(board);

        ResponseEntity<Void> response = boardController.updateBoard(board, 1);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(boardService, times(1)).getBoardById(1);
        verify(boardService, times(1)).save(any(Board.class));
    }

    @Test
    void testDeleteBoard() {
        Board board = new Board();
        when(boardService.getBoardById(1)).thenReturn(Optional.of(board));
        doNothing().when(boardService).delete(1);

        ResponseEntity<Void> response = boardController.deleteBoard(1);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(boardService, times(1)).getBoardById(1);
        verify(boardService, times(1)).delete(1);
    }

    @Test
    void testGetBoardByMatchId() {
        Board board = new Board();
        when(boardService.getBoardByMatchId(1)).thenReturn(Optional.of(board));

        Board foundBoard = boardController.getBoardByMatchId(1);

        assertEquals(board, foundBoard);
        verify(boardService, times(1)).getBoardByMatchId(1);
    }

    @Test
    void testGetTurnoByBoardId() {
        Board board = new Board();
        board.setTurno(Colour.GREEN);
        when(boardService.getBoardById(1)).thenReturn(Optional.of(board));

        Colour turno = boardController.getTurnoByBoardId(1);

        assertEquals(Colour.GREEN, turno);
        verify(boardService, times(1)).getBoardById(1);
    }

    @Test
    void testInitializeSalmones() {
        Board board = new Board();
        when(boardService.getBoardById(1)).thenReturn(Optional.of(board));
        when(boardService.initializeSalmones(1)).thenReturn(Arrays.asList(new Salmon(), new Salmon()));

        ResponseEntity<?> response = boardController.initializeSalmones(1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(boardService, times(1)).initializeSalmones(1);
    }

    @Test
    void testGetTileCountByBoardId() {
        Board board = new Board();
        board.setTileCount(10);
        when(boardService.getBoardById(1)).thenReturn(Optional.of(board));

        int tileCount = boardController.getTileCountByBoardId(1);

        assertEquals(10, tileCount);
        verify(boardService, times(1)).getBoardById(1);
    }

    @Test
    void testNextTurn() {
        Board board = new Board();
        when(boardService.getBoardById(1)).thenReturn(Optional.of(board));
        when(boardService.updateTurno(board)).thenReturn(new BoardTurnos());

        ResponseEntity<BoardTurnos> response = boardController.nextTurn(1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(boardService, times(1)).getBoardById(1);
        verify(boardService, times(1)).updateTurno(board);
    }

    @Test
    void testGetTurnoTileByBoardId() {
        Board board = new Board();
        board.setTurnoTile(Colour.RED);
        when(boardService.getBoardById(1)).thenReturn(Optional.of(board));

        Colour turnoTile = boardController.getTurnoTileByBoardId(1);

        assertEquals(Colour.RED, turnoTile);
        verify(boardService, times(1)).getBoardById(1);
    }

    @Test
    void testGetWinner() {
        Board board = new Board();
        User user = new User();
        board.setWinner(user);
        when(boardService.getBoardById(1)).thenReturn(Optional.of(board));

        ResponseEntity<User> response = boardController.getWinner(1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(user, response.getBody());
        verify(boardService, times(1)).getBoardById(1);
    }

    @Test
    void testSendMessageToChat() {
        Board board = new Board();
        Player player = new Player();
        User user = new User();
        user.setId(1);
        player.setUser(user);
        board.setMatch(new Match());
        board.getMatch().setPlayers(Arrays.asList(player));
        when(boardService.getBoardById(1)).thenReturn(Optional.of(board));
        when(userService.findCurrentUser()).thenReturn(user);
        when(chatService.saveMessage(any(Board.class), any(Player.class), anyString())).thenReturn(new Message());

        ResponseEntity<?> response = boardController.sendMessageToChat(1, "Hello");

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(chatService, times(1)).saveMessage(any(Board.class), any(Player.class), anyString());
    }

    @Test
    void testGetChatMessages() {
        Board board = new Board();
        when(boardService.getBoardById(1)).thenReturn(Optional.of(board));
        when(chatService.getMessagesByBoard(board)).thenReturn(Arrays.asList(new Message(), new Message()));

        ResponseEntity<List<Message>> response = boardController.getChatMessages(1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(2, response.getBody().size());
        verify(chatService, times(1)).getMessagesByBoard(board);
    }

    @Test
    void testGetFriendsBoards() {
        when(boardService.getFriendsBoards()).thenReturn(Arrays.asList(new Board(), new Board()));

        ResponseEntity<List<Board>> response = boardController.getFriendsBoards();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(2, response.getBody().size());
        verify(boardService, times(1)).getFriendsBoards();
    }
}