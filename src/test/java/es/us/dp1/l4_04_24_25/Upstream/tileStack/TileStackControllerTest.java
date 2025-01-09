package es.us.dp1.l4_04_24_25.Upstream.tileStack;

import java.util.Optional;
import java.util.List;
import java.util.Arrays;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import es.us.dp1.l4_04_24_25.Upstream.board.Board;
import es.us.dp1.l4_04_24_25.Upstream.board.BoardService;
import es.us.dp1.l4_04_24_25.Upstream.exceptions.ResourceNotFoundException;
import es.us.dp1.l4_04_24_25.Upstream.tile.TileType;


@ExtendWith(MockitoExtension.class)
public class TileStackControllerTest {

    @Mock
    private TileStackService tileStackService;

    @Mock
    private BoardService boardService;

    @InjectMocks
    private TileStackController tileStackController;

    private TileStack tileStack;

    @BeforeEach
    void setUp() {
        tileStack = new TileStack();
        tileStack.setId(1);
        tileStack.setImage("/test_image.png");
        tileStack.setType(TileType.WATER);
        tileStack.setUsed(false);
    }

    @Test
    void testUpdateTileStack_Success() {
        when(tileStackService.getTileStackById(anyInt())).thenReturn(Optional.of(tileStack));
        when(tileStackService.save(any(TileStack.class))).thenReturn(tileStack);

        TileStack updatedTileStack = new TileStack();
        updatedTileStack.setImage("/updated_image.png");
        updatedTileStack.setType(TileType.EAGLE);

        ResponseEntity<Void> response = tileStackController.updateTileStack(updatedTileStack, 1);

        verify(tileStackService).getTileStackById(1);
        verify(tileStackService).save(any(TileStack.class));

        assert(response.getStatusCode() == HttpStatus.NO_CONTENT);
    }

    @Test
    void testUpdateTileStack_NotFound() {
        when(tileStackService.getTileStackById(anyInt())).thenReturn(Optional.empty());

        TileStack updatedTileStack = new TileStack();
        updatedTileStack.setImage("/updated_image.png");
        updatedTileStack.setType(TileType.EAGLE);

        try {
            tileStackController.updateTileStack(updatedTileStack, 1);
        } catch (ResourceNotFoundException e) {
            assert(e.getMessage().contains("TileStack"));
        }

        verify(tileStackService).getTileStackById(1);
    }

    @Test
    void testGetTileStackByBoardId_Success() {
        when(tileStackService.getTileStackByBoardId(anyInt())).thenReturn(tileStack);

        TileStack result = tileStackController.getTileStackByBoardId(1);

        verify(tileStackService).getTileStackByBoardId(1);
        assert(result.equals(tileStack));
    }

    @Test
    void testGetTileStackByBoardId_NotFound() {
        when(tileStackService.getTileStackByBoardId(anyInt())).thenReturn(null);

        TileStack result = tileStackController.getTileStackByBoardId(1);

        verify(tileStackService).getTileStackByBoardId(1);
        assert(result == null);
    }

    @Test
    void testGetTileStackById_Success() {
        when(tileStackService.getTileStackById(anyInt())).thenReturn(Optional.of(tileStack));

        TileStack result = tileStackController.getTileStackById(1);

        verify(tileStackService).getTileStackById(1);
        assert(result.equals(tileStack));
    }

    @Test
    void testGetTileStackById_NotFound() {
        when(tileStackService.getTileStackById(anyInt())).thenReturn(Optional.empty());

        try {
            tileStackController.getTileStackById(1);
        } catch (ResourceNotFoundException e) {
            assert(e.getMessage().contains("TileStack"));
        }

        verify(tileStackService).getTileStackById(1);
    }

    @Test
    void testGetAllTileStacks() {
        TileStack tileStack1 = new TileStack();
        TileStack tileStack2 = new TileStack();
        List<TileStack> tileStacks = Arrays.asList(tileStack1, tileStack2);

        when(tileStackService.getAllTileStacks()).thenReturn(tileStacks);

        List<TileStack> result = tileStackController.getAllTileStacks();

        verify(tileStackService).getAllTileStacks();
        assert(result.size() == 2);
    }

    @Test
    void testCreateTileStack_BoardNotFound() {
        when(boardService.getBoardById(anyInt())).thenReturn(Optional.empty());

        try {
            tileStackController.createTileStack(1);
        } catch (ResourceNotFoundException e) {
            assert(e.getMessage().contains("Board"));
        }

        verify(boardService).getBoardById(1);
    }

    @Test
    void testDeleteTileStack_Success() {
        ResponseEntity<Void> response = tileStackController.deleteTileStack(1);

        verify(tileStackService).delete(1);
        assert(response.getStatusCode() == HttpStatus.NO_CONTENT);
    }
}