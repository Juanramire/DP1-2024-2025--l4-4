package es.us.dp1.l4_04_24_25.Upstream.tile;
/* 
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import es.us.dp1.l4_04_24_25.Upstream.board.Board;
import es.us.dp1.l4_04_24_25.Upstream.board.BoardService;
import es.us.dp1.l4_04_24_25.Upstream.exceptions.ResourceNotFoundException;
import es.us.dp1.l4_04_24_25.Upstream.tileStack.TileStackService;



@ExtendWith(MockitoExtension.class)
public class TileControllerTest {

    @Mock
    private TileService tileService;

    @Mock
    private BoardService boardService;

    @Mock
    private TileStackService tileStackService;

    @InjectMocks
    private TileController tileController;

    private Tile tile;
    private Board board;

    @BeforeEach
    void setUp() {
        tile = new Tile();
        tile.setId(1);
        tile.setCapacity(5);
        tile.setImage("image.png");
        tile.setType(TileType.WATER);
        tile.setX(1);
        tile.setY(1);

        board = new Board();
        board.setId(1);
    }

    @Test
    void testGetAllTiles() {
        when(tileService.getAllTile()).thenReturn(Arrays.asList(tile));

        List<Tile> tiles = tileController.getAllTiles();

        assertNotNull(tiles);
        assertEquals(1, tiles.size());
        assertEquals(tile, tiles.get(0));
    }

    @Test
    void testGetTileById() {
        when(tileService.getTileById(1)).thenReturn(tile);

        Tile foundTile = tileController.getTileById(1);

        assertNotNull(foundTile);
        assertEquals(tile, foundTile);
    }

    @Test
    void testGetTileById_NotFound() {
        when(tileService.getTileById(1)).thenReturn(null);

        try {
            tileController.getTileById(1);
        } catch (ResourceNotFoundException e) {
            assertEquals("Tile not found with id : '1'", e.getMessage());
        }
    }

    /* @Test
    void testCreateTile() {
        when(boardService.getBoardById(anyInt())).thenReturn(Optional.of(board));
        when(tileService.save(any(Tile.class))).thenReturn(tile);

        ResponseEntity<Tile> response = tileController.createTile(1, tile);

        assertNotNull(response);
        assertEquals(201, response.getStatusCodeValue());
        assertEquals(tile, response.getBody());
    } 
    @Test
    void testDeleteTile() {
        tileController.deleteTile(1);

        verify(tileService, times(1)).delete(1);
    }

    @Test
    void testMoveSalmonToTile() {
        tileController.moveSalmonToTile(1, 1);

        verify(tileService, times(1)).moveSalmonToTile(1, 1);
    }

    @Test
    void testGetTilesByBoardId() {
        when(tileService.getTilesByBoardId(1)).thenReturn(Arrays.asList(tile));

        List<Tile> tiles = tileController.getTilesByBoardId(1);

        assertNotNull(tiles);
        assertEquals(1, tiles.size());
        assertEquals(tile, tiles.get(0));
    }
}
 */