package es.us.dp1.l4_04_24_25.Upstream.tile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith; 
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import es.us.dp1.l4_04_24_25.Upstream.salmon.Salmon;
import es.us.dp1.l4_04_24_25.Upstream.salmon.SalmonRepository;
import es.us.dp1.l4_04_24_25.Upstream.tile.Tile;
import es.us.dp1.l4_04_24_25.Upstream.tile.TileRepository;
import es.us.dp1.l4_04_24_25.Upstream.tile.TileService;

@ExtendWith(MockitoExtension.class)
public class TileServiceTest {

    @Mock
    private TileRepository tileRepository;
    
    @Mock
    private SalmonRepository salmonRepository;


      @InjectMocks
    private TileService tileService;

    private Tile tile;
    private Salmon salmon;

    @BeforeEach
    void setUp() {
        tile = new Tile(); // Configura los atributos necesarios para Tile
        tile.setId(1);
        tile.setCapacity(5);

        salmon = new Salmon(); // Configura los atributos necesarios para Salmon
        salmon.setId(1);
    }

    @Test
    void testGetAllTile() {
        when(tileRepository.findAll()).thenReturn(List.of(tile));

        Iterable<Tile> result = tileService.getAllTile();

        assertNotNull(result);
        assertEquals(1, ((List<Tile>) result).size());
        verify(tileRepository, times(1)).findAll();
    }

    @Test
    void testGetTileById() {
        when(tileRepository.getTileById(1)).thenReturn(Optional.of(tile));

        Tile result = tileService.getTileById(1);

        assertNotNull(result);
        assertEquals(1, result.getId());
        verify(tileRepository, times(1)).getTileById(1);
    }

    @Test
    void testSaveTile() {
        when(tileRepository.save(tile)).thenReturn(tile);

        Tile result = tileService.save(tile);

        assertNotNull(result);
        assertEquals(tile.getId(), result.getId());
        verify(tileRepository, times(1)).save(tile);
    }

    @Test
    void testDeleteTile() {
        tileService.delete(1);

        verify(tileRepository, times(1)).deleteById(1);
    }

    /* @Test
    void testMoveSalmonToTile() {
        Tile targetTile = new Tile();
        targetTile.setId(2);
        targetTile.setCapacity(5);
        
        when(salmonRepository.getSalmonById(1)).thenReturn(Optional.of(salmon));
        when(tileRepository.getTileById(2)).thenReturn(Optional.of(targetTile));
        when(tileRepository.findTileBySalmonId(1)).thenReturn(Optional.empty());
        when(tileRepository.save(any(Tile.class))).thenReturn(targetTile);

        tileService.moveSalmonToTile(1, 2);

        verify(salmonRepository, times(1)).getSalmonById(1);
        verify(tileRepository, times(1)).getTileById(2);
        verify(tileRepository, times(1)).save(targetTile);
        assertTrue(targetTile.getSalmons().contains(salmon));
    } */

    /* @Test
    void testMoveSalmonToTileThrowsExceptionWhenTileIsFull() {
        tile.setCapacity(1);
        tile.getSalmons().add(salmon); // Simula que ya está lleno

        when(salmonRepository.getSalmonById(1)).thenReturn(Optional.of(salmon));
        when(tileRepository.getTileById(1)).thenReturn(Optional.of(tile));

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            tileService.moveSalmonToTile(1, 1);
        });

        assertEquals("La loseta no tiene espacio suficiente", exception.getMessage());
        verify(tileRepository, never()).save(any(Tile.class));
    }
 */
    
}
