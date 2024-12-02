package es.us.dp1.l4_04_24_25.Upstream.tileStack;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;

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

     @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTileStack(@PathVariable("id") Integer id){
        tileStackService.delete(id);
        return ResponseEntity.noContent().build();
    }
   
}
