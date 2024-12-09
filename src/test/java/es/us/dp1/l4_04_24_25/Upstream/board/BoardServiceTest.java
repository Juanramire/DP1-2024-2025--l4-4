package es.us.dp1.l4_04_24_25.Upstream.board;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.anyInt;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import es.us.dp1.l4_04_24_25.Upstream.exceptions.ResourceNotFoundException;
import es.us.dp1.l4_04_24_25.Upstream.match.MatchRepository;
import es.us.dp1.l4_04_24_25.Upstream.match.MatchService;
import es.us.dp1.l4_04_24_25.Upstream.salmon.SalmonRepository;

@ExtendWith(MockitoExtension.class)
public class BoardServiceTest {

    @Mock
    private BoardRepository boardRepository;

    @Mock
    private SalmonRepository salmonRepository;

    @Mock
    private MatchRepository matchRepository;

    @InjectMocks
    private BoardService boardService;

    @InjectMocks
    private MatchService matchService;

    private Board board;

    @BeforeEach
    void setUp() {
        board = new Board();
        board.setId(1);
    }

    @Test
    void testGetAllBoards() {
        when(boardRepository.findAll()).thenReturn(List.of(board));

        List<Board> result = boardService.getAllBoards();

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(board, result.get(0));
        verify(boardRepository, times(1)).findAll();
    }

    @Test
    void testGetBoardByIdFound() {
        when(boardRepository.findById(1)).thenReturn(Optional.of(board));

        Optional<Board> result = boardService.getBoardById(1);

        assertTrue(result.isPresent());
        assertEquals(board, result.get());
        verify(boardRepository, times(1)).findById(1);
    }

    @Test
    void testGetBoardByIdNotFound() {
        when(boardRepository.findById(1)).thenReturn(Optional.empty());

        Optional<Board> result = boardService.getBoardById(1);

        assertFalse(result.isPresent());
        verify(boardRepository, times(1)).findById(1);
    }

    @Test
    void testSaveBoard() {
        when(boardRepository.save(board)).thenReturn(board);

        Board result = boardService.save(board);

        assertNotNull(result);
        assertEquals(board, result);
        verify(boardRepository, times(1)).save(board);
    }

    @Test
    void testDeleteBoard() {
        boardService.delete(1);

        verify(boardRepository, times(1)).deleteById(1);
    }

    /* @Test
    void testInitializeSalmones_Success() {
        Board board = new Board();
        board.setId(101);
        Match match = new Match();
        match.setId(101);
        board.setMatch(match);

        Player player1 = new Player();
        Player player2 = new Player();
        List<Player> players = List.of(player1, player2);

        when(boardRepository.findSalmonsByBoardId(anyInt())).thenReturn(List.of());
        when(boardRepository.findById(anyInt())).thenReturn(Optional.of(board));
        when(matchService.findPlayersByMatchId(101)).thenReturn(players);
        when(salmonRepository.save(any(Salmon.class))).thenAnswer(invocation -> invocation.getArgument(0));

        List<Salmon> result = boardService.initializeSalmones(1);

        assertNotNull(result);
        assertEquals(8, result.size()); // 4 initial tiles * 2 players
        verify(boardRepository, times(1)).findSalmonsByBoardId(1);
        verify(boardRepository, times(1)).findById(1);
        verify(matchService, times(1)).findPlayersByMatchId(1);
        verify(salmonRepository, times(8)).save(any(Salmon.class));
    } */

    @Test
    void testInitializeSalmones_BoardNotFound() {
        when(boardRepository.findSalmonsByBoardId(anyInt())).thenReturn(List.of());
        when(boardRepository.findById(anyInt())).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> boardService.initializeSalmones(1));
        verify(boardRepository, times(1)).findSalmonsByBoardId(1);
        verify(boardRepository, times(1)).findById(1);
    }

    @Test
    void testValidateTilePlacement_Success() {
        Board board = new Board();
        board.setId(1);
        board.setTileCount(6);
        when(boardRepository.findById(1)).thenReturn(Optional.of(board));

        boardService.validateTilePlacement(1, 4, 1);

        verify(boardRepository, times(1)).findById(1);
    }

    @Test
    void testValidateTilePlacement_BoardNotFound() {
        when(boardRepository.findById(1)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> boardService.validateTilePlacement(1, 4, 1));
        verify(boardRepository, times(1)).findById(1);
    }

    @Test
    void testValidateTilePlacement_InvalidX() {
        Board board = new Board();
        board.setId(1);
        board.setTileCount(6);
        when(boardRepository.findById(1)).thenReturn(Optional.of(board));

        assertThrows(IllegalArgumentException.class, () -> boardService.validateTilePlacement(1, 3, 1));
        verify(boardRepository, times(1)).findById(1);
    }

    

   
}
