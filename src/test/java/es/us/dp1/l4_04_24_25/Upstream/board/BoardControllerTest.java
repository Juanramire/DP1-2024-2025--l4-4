package es.us.dp1.l4_04_24_25.Upstream.board;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.anyInt;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import es.us.dp1.l4_04_24_25.Upstream.exceptions.ResourceNotFoundException;
import es.us.dp1.l4_04_24_25.Upstream.match.MatchService;
import es.us.dp1.l4_04_24_25.Upstream.player.Colour;
import es.us.dp1.l4_04_24_25.Upstream.salmon.Salmon;

@ExtendWith(MockitoExtension.class)
public class BoardControllerTest {

    @Mock
    private BoardService boardService;

    @Mock
    private MatchService matchService;

    @InjectMocks
    private BoardController boardController;

    private Board board;

    @BeforeEach
    void setUp() {
        board = new Board();
        board.setId(1);
    }

    /* @Test
    void testCreateBoard_Success() {
        Match match = new Match();
        match.setId(1);
        Player player1 = new Player();
        Player player2 = new Player();
        match.setPlayers(List.of(player1, player2));

        when(matchService.getMatchById(anyInt())).thenReturn(Optional.of(match));
        when(boardService.save(any(Board.class))).thenAnswer(invocation -> {
            Board board = invocation.getArgument(0);
            board.setId(1);
            return board;
        });

        ResponseEntity<Board> response = boardController.createBoard(1);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().getId());
        assertEquals(match, response.getBody().getMatch());
        assertEquals(Colour.GREEN, response.getBody().getTurno());
    } */

    @Test
    void testGetBoardById_Success() {
        when(boardService.getBoardById(anyInt())).thenReturn(Optional.of(board));

        Board result = boardController.getBoardById(1);

        assertEquals(board, result);
    }

    @Test
    void testGetBoardById_NotFound() {
        when(boardService.getBoardById(anyInt())).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> boardController.getBoardById(1));
    }

    @Test
    void testCreateBoard_MatchNotFound() {
        when(matchService.getMatchById(anyInt())).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> boardController.createBoard(1));
    }

    @Test
    void testDeleteBoard_Success() {
        when(boardService.getBoardById(anyInt())).thenReturn(Optional.of(board));

        ResponseEntity<Void> response = boardController.deleteBoard(1);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
    }

    @Test
    void testDeleteBoard_NotFound() {
        when(boardService.getBoardById(anyInt())).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> boardController.deleteBoard(1));
    }

    @Test
    void testGetAllBoards() {
        List<Board> boards = List.of(board);
        when(boardService.getAllBoards()).thenReturn(boards);

        List<Board> result = boardController.getAllBoards();

        assertEquals(boards, result);
    }

    @Test
    void testUpdateBoard_Success() {
        when(boardService.getBoardById(anyInt())).thenReturn(Optional.of(board));
        when(boardService.save(board)).thenReturn(board);

        Board updatedBoard = new Board();
        updatedBoard.setId(1);

        ResponseEntity<Void> response = boardController.updateBoard(updatedBoard, 1);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
    }

    @Test
    void testUpdateBoard_NotFound() {
        when(boardService.getBoardById(anyInt())).thenReturn(Optional.empty());

        Board updatedBoard = new Board();
        updatedBoard.setId(1);

        assertThrows(ResourceNotFoundException.class, () -> boardController.updateBoard(updatedBoard, 1));
    }

    @Test
    void testGetBoardByMatchId_Success() {
        when(boardService.getBoardByMatchId(anyInt())).thenReturn(Optional.of(board));

        Board result = boardController.getBoardByMatchId(1);

        assertEquals(board, result);
    }

    @Test
    void testGetBoardByMatchId_NotFound() {
        when(boardService.getBoardByMatchId(anyInt())).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> boardController.getBoardByMatchId(1));
    }

    private static final Colour[] COLOURS = {Colour.GREEN, Colour.RED, Colour.PURPLE, Colour.YELLOW, Colour.ORANGE};

    @Test
    void testGetTurnoByBoardId_Success() {
        when(boardService.getBoardById(anyInt())).thenReturn(Optional.of(board));
        board.setTurno(Colour.GREEN);

        Colour result = boardController.getTurnoByBoardId(1);

        assertEquals(Colour.GREEN, result);
    }

    @Test
    void testGetTurnoByBoardId_NotFound() {
        when(boardService.getBoardById(anyInt())).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> boardController.getTurnoByBoardId(1));
    }

    @Test
    void testInitializeSalmones_Success() {
        List<Salmon> salmons = List.of(new Salmon());
        when(boardService.initializeSalmones(anyInt())).thenReturn(salmons);

        ResponseEntity<?> response = boardController.initializeSalmones(1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(salmons, response.getBody());
    }

    @Test
    void testInitializeSalmones_BoardNotFound() {
        when(boardService.initializeSalmones(anyInt())).thenThrow(new NoSuchElementException());

        ResponseEntity<?> response = boardController.initializeSalmones(1);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    void testGetTileCountByBoardId_Success() {
        when(boardService.getBoardById(anyInt())).thenReturn(Optional.of(board));
        board.setTileCount(10);

        int result = boardController.getTileCountByBoardId(1);

        assertEquals(10, result);
    }

    @Test
    void testGetTileCountByBoardId_NotFound() {
        when(boardService.getBoardById(anyInt())).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> boardController.getTileCountByBoardId(1));
    }
}
