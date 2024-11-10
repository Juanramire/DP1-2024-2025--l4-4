package es.us.dp1.l4_04_24_25.Upstream.board;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class BoardServiceTest {

    @Mock
    private BoardRepository boardRepository;

    @InjectMocks
    private BoardService boardService;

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
}
