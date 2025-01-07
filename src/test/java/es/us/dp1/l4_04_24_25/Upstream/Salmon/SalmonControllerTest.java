package es.us.dp1.l4_04_24_25.Upstream.salmon;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import es.us.dp1.l4_04_24_25.Upstream.board.BoardService;
import es.us.dp1.l4_04_24_25.Upstream.tile.Coordenadas;
import es.us.dp1.l4_04_24_25.Upstream.tile.Tile;
import es.us.dp1.l4_04_24_25.Upstream.tile.TileService;



@ExtendWith(MockitoExtension.class)
public class SalmonControllerTest {

    @Mock
    private SalmonService salmonService;

    @Mock
    private TileService tileService;

    @Mock
    private BoardService boardService;

    @InjectMocks
    private SalmonController salmonController;

    private Salmon salmon;
    private Tile tile;
    private Coordenadas coordenadas;

    @BeforeEach
    public void setUp() {
        salmon = new Salmon();
        tile = new Tile();
        coordenadas = new Coordenadas();
    }

   /*  @Test
    public void testMoveSwimSuccess() {
        when(salmonService.getSalmonById(1)).thenReturn(salmon);
        when(tileService.getTileByCoordenadas(1, 1)).thenReturn(tile);
        when(salmonService.canSwimToTile(salmon, tile)).thenReturn(true);

        ResponseEntity<String> response = salmonController.move(1, coordenadas);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("El salmón se ha movido a una nueva loseta.", response.getBody());
        verify(salmonService).swim(salmon, tile);
    }

    @Test
    public void testMoveJumpSuccess() {
        when(salmonService.getSalmonById(1)).thenReturn(salmon);
        when(tileService.getTileByCoordenadas(1, 1)).thenReturn(tile);
        when(salmonService.canSwimToTile(salmon, tile)).thenReturn(false);
        when(salmonService.canJumpToTile(salmon, tile)).thenReturn(true);

        ResponseEntity<String> response = salmonController.move(1, coordenadas);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("El salmón se ha movido a una nueva loseta.", response.getBody());
        verify(salmonService).jump(salmon, tile);
    }

    @Test
    public void testMoveFailure() {
        when(salmonService.getSalmonById(1)).thenReturn(salmon);
        when(tileService.getTileByCoordenadas(1, 1)).thenReturn(tile);
        when(salmonService.canSwimToTile(salmon, tile)).thenReturn(false);
        when(salmonService.canJumpToTile(salmon, tile)).thenReturn(false);

        ResponseEntity<String> response = salmonController.move(1, coordenadas);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals("Movimiento no permitido.", response.getBody());
    } */

    @Test
    public void testGetSalmonByBoard() {
        List<Salmon> salmonList = Arrays.asList(new Salmon(), new Salmon());
        when(salmonService.getSalmonByBoard(1)).thenReturn(salmonList);

        ResponseEntity<List<Salmon>> response = salmonController.getSalmonByBoard(1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(salmonList, response.getBody());
    }

    /* @Test
    public void testMoveSwimSuccess() {
        when(salmonService.getSalmonById(1)).thenReturn(salmon);
        when(tileService.getTileByCoordenadas(coordenadas.getX(), coordenadas.getY(),)).thenReturn(tile);
        when(salmonService.canSwimToTile(salmon, tile)).thenReturn(true);
        when(salmonService.updatePosition(1, tile)).thenReturn(true);

        ResponseEntity<String> response = salmonController.move(1, coordenadas);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("El salmón se ha movido a una nueva loseta.true", response.getBody());
        verify(salmonService).swim(salmon, tile);
    } */

    /* @Test
    public void testMoveJumpSuccess() {
        when(salmonService.getSalmonById(1)).thenReturn(salmon);
        when(tileService.getTileByCoordenadas(coordenadas.getX(), coordenadas.getY())).thenReturn(tile);
        when(salmonService.canSwimToTile(salmon, tile)).thenReturn(false);
        when(salmonService.canJumpToTile(salmon, tile)).thenReturn(true);
        when(salmonService.updatePosition(1, tile)).thenReturn(true);

        ResponseEntity<String> response = salmonController.move(1, coordenadas);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("El salmón se ha movido a una nueva loseta.true", response.getBody());
        verify(salmonService).jump(salmon, tile);
    } */

    /* @Test
    public void testMoveFailure() {
        when(salmonService.getSalmonById(1)).thenReturn(salmon);
        when(tileService.getTileByCoordenadas(coordenadas.getX(), coordenadas.getY())).thenReturn(tile);
        when(salmonService.canSwimToTile(salmon, tile)).thenReturn(false);
        when(salmonService.canJumpToTile(salmon, tile)).thenReturn(false);

        ResponseEntity<String> response = salmonController.move(1, coordenadas);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals("Movimiento no permitido.", response.getBody());
    } */
}
