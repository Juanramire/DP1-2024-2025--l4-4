package es.us.dp1.l4_04_24_25.Upstream.tileStack;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import es.us.dp1.l4_04_24_25.Upstream.board.Board;
import es.us.dp1.l4_04_24_25.Upstream.board.BoardService;
import es.us.dp1.l4_04_24_25.Upstream.exceptions.ResourceNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

class TileStackControllerTest {

    @Mock
    private TileStackService tileStackService;

    @Mock
    private BoardService boardService;

    @InjectMocks
    private TileStackController tileStackController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllTileStacks() {
        // Arrange
        TileStack tileStack1 = new TileStack();
        TileStack tileStack2 = new TileStack();
        when(tileStackService.getAllTileStacks()).thenReturn(Arrays.asList(tileStack1, tileStack2));

        // Act
        List<TileStack> result = tileStackController.getAllTileStacks();

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        verify(tileStackService, times(1)).getAllTileStacks();
    }

    @Test
    void testGetTileStackById_Success() {
        // Arrange
        TileStack tileStack = new TileStack();
        when(tileStackService.getTileStackById(1)).thenReturn(Optional.of(tileStack));

        // Act
        TileStack result = tileStackController.getTileStackById(1);

        // Assert
        assertNotNull(result);
        verify(tileStackService, times(1)).getTileStackById(1);
    }

    @Test
    void testGetTileStackById_NotFound() {
        // Arrange
        when(tileStackService.getTileStackById(1)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(ResourceNotFoundException.class, () -> tileStackController.getTileStackById(1));
        verify(tileStackService, times(1)).getTileStackById(1);
    }

    @Test
    void testCreateTileStack() {
        // Arrange
        Board board = new Board();
        when(boardService.getBoardById(1)).thenReturn(Optional.of(board));

        // Act
        ResponseEntity<TileStack> response = tileStackController.createTileStack(1);

        // Assert
        assertNotNull(response);
        assertEquals(201, response.getStatusCodeValue());
        verify(boardService, times(1)).getBoardById(1);
        verify(tileStackService, times(26)).save(any(TileStack.class)); // 26 TileStacks creados
    }

    @Test
    void testCreateTileStack_BoardNotFound() {
        // Arrange
        when(boardService.getBoardById(1)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(ResourceNotFoundException.class, () -> tileStackController.createTileStack(1));
        verify(boardService, times(1)).getBoardById(1);
        verify(tileStackService, never()).save(any(TileStack.class));
    }

    @Test
    void testDeleteTileStack() {
        // Act
        ResponseEntity<Void> response = tileStackController.deleteTileStack(1);

        // Assert
        assertNotNull(response);
        assertEquals(204, response.getStatusCodeValue());
        verify(tileStackService, times(1)).delete(1);
    }

    @Test
    void testUpdateTileStack() {
        // Arrange
        TileStack existingTileStack = new TileStack();
        TileStack updatedTileStack = new TileStack();
        updatedTileStack.setUsed(true);

        when(tileStackService.getTileStackById(1)).thenReturn(Optional.of(existingTileStack));

        // Act
        ResponseEntity<Void> response = tileStackController.updateTileStack(updatedTileStack, 1);

        // Assert
        assertNotNull(response);
        assertEquals(204, response.getStatusCodeValue());
        verify(tileStackService, times(1)).save(existingTileStack);
    }

    @Test
    void testGetTileStackByBoardId() {
        // Arrange
        TileStack tileStack = new TileStack();
        when(tileStackService.getTileStackByBoardId(1)).thenReturn(tileStack);

        // Act
        TileStack result = tileStackController.getTileStackByBoardId(1);

        // Assert
        assertNotNull(result);
        verify(tileStackService, times(1)).getTileStackByBoardId(1);
    }
}
