package es.us.dp1.l4_04_24_25.Upstream.board;

import java.util.Arrays;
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
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;

import es.us.dp1.l4_04_24_25.Upstream.exceptions.ResourceNotFoundException;
import es.us.dp1.l4_04_24_25.Upstream.match.MatchRepository;
import es.us.dp1.l4_04_24_25.Upstream.match.MatchService;
import es.us.dp1.l4_04_24_25.Upstream.salmon.Salmon;
import es.us.dp1.l4_04_24_25.Upstream.salmon.SalmonRepository;
import es.us.dp1.l4_04_24_25.Upstream.tile.TileService;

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

    @Mock
    private MatchService matchService;

    @Mock
    private TileService tileService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testGetAllBoards() {
        Board board1 = new Board();
        board1.setId(1);

        Board board2 = new Board();
        board2.setId(2);

        List<Board> mockBoardList = Arrays.asList(board1, board2);

        when(boardRepository.findAll()).thenReturn(mockBoardList);

        List<Board> result = boardService.getAllBoards();

        assertNotNull(result);
        assertEquals(2, result.size());

        verify(boardRepository).findAll();
    }

    @Test
    void testGetBoardByIdFound() {
        // Inicializar el objeto Board
        Board board = new Board();
        board.setId(1);

        // Configurar el comportamiento del mock
        when(boardRepository.findById(1)).thenReturn(Optional.of(board));

        // Llamar al método a probar
        Optional<Board> result = boardService.getBoardById(1);

        // Verificar el resultado
        assertTrue(result.isPresent());
        assertEquals(board, result.get());

        // Verificar que el repositorio fue llamado exactamente una vez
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
    public void testSaveBoard() {
        // Crear un objeto Board de ejemplo
        Board board = new Board();
        board.setId(1); // Asignar un ID de ejemplo

        // Configurar el comportamiento del mock de boardRepository
        when(boardRepository.save(board)).thenReturn(board);

        // Llamar al método a probar
        Board result = boardService.save(board);

        // Verificar que el resultado sea el esperado
        assertNotNull(result);
        assertEquals(board, result);

        // Verificar que el método del repositorio fue llamado correctamente
        verify(boardRepository).save(board);
    }

    @Test
    void testDeleteBoard() {
        boardService.delete(1);

        verify(boardRepository, times(1)).deleteById(1);
    }

    @Test
    public void testGetBoardByMatchId() {
        Board board = new Board();
        board.setId(1);

        when(boardRepository.findBoardByMatchId(1)).thenReturn(Optional.of(board));

        Optional<Board> result = boardService.getBoardByMatchId(1);

        assertTrue(result.isPresent());
        assertEquals(board, result.get());

        verify(boardRepository).findBoardByMatchId(1);
    }

    @Test
    public void testInitializeSalmones_BoardNotFound() {
        when(boardRepository.findSalmonsByBoardId(anyInt())).thenReturn(List.of());
        when(boardRepository.findById(anyInt())).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> boardService.initializeSalmones(1));
        verify(boardRepository, times(1)).findSalmonsByBoardId(1);
        verify(boardRepository, times(1)).findById(1);
    }

    @Test
    public void testValidateTilePlacement_Success() {
        Board board = new Board();
        board.setId(1);
        board.setTileCount(6);
        when(boardRepository.findById(1)).thenReturn(Optional.of(board));

        boardService.validateTilePlacement(1, 4, 1);

        verify(boardRepository, times(1)).findById(1);
    }

    @Test
    public void testValidateTilePlacement_BoardNotFound() {
        when(boardRepository.findById(1)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> boardService.validateTilePlacement(1, 4, 1));
        verify(boardRepository, times(1)).findById(1);
    }

    @Test
    public void testValidateTilePlacement_InvalidX() {
        Board board = new Board();
        board.setId(1);
        board.setTileCount(6);
        when(boardRepository.findById(1)).thenReturn(Optional.of(board));

        assertThrows(IllegalArgumentException.class, () -> boardService.validateTilePlacement(1, 3, 1));
        verify(boardRepository, times(1)).findById(1);
    }

    @Test
    public void testInitializeSalmones() {
        // Datos de entrada
        Integer boardId = 1;

        // Mock de Salmon existente
        Salmon salmon = new Salmon();
        salmon.setId(1);
        List<Salmon> existingSalmons = List.of(salmon);

        // Configuración de los mocks
        when(boardRepository.findSalmonsByBoardId(boardId)).thenReturn(existingSalmons);

        // Llamada al método
        List<Salmon> result = boardService.initializeSalmones(boardId);

        // Verificaciones
        assertNotNull(result);
        assertEquals(existingSalmons, result); // Debería devolver los salmones existentes
        verify(boardRepository, times(1)).findSalmonsByBoardId(boardId);
        verifyNoMoreInteractions(boardRepository, matchService); // No se deberían hacer más llamadas
    }

   

}
