package es.us.dp1.l4_04_24_25.Upstream.salmon;

/* import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import es.us.dp1.l4_04_24_25.Upstream.tile.Tile;

@ExtendWith(MockitoExtension.class)
public class SalmonServiceTest {

    @Mock
    private SalmonRepository salmonRepository;

    @InjectMocks
    private SalmonService salmonService;

    private Salmon salmon;
    private Tile originTile;
    private Tile adjacentTile;   // Una loseta adyacente para nadar
    private Tile distantTile;    // Una loseta a dos posiciones para saltar

    @BeforeEach
    void setUp() {
        salmon = new Salmon();
        salmon.setId(1);
        salmon.setX(0);
        salmon.setY(0);

       /*  originTile = new Tile(0, 0);
        adjacentTile = new Tile(1, 0); // Adyacente en el eje X para nadar
        distantTile = new Tile(2, 0);   // Dos posiciones en el eje X para saltar
    }

    @Test
    void testSwimValidMove() {
        when(salmonRepository.findById(1)).thenReturn(Optional.of(salmon));

        boolean result = salmonService.swim(1, adjacentTile);

        assertTrue(result);
        assertEquals(1, salmon.getX());
        assertEquals(0, salmon.getY());
        verify(salmonRepository, times(1)).save(salmon);
    }

    @Test
    void testSwimInvalidMove() {
        when(salmonRepository.findById(1)).thenReturn(Optional.of(salmon));

        boolean result = salmonService.swim(1, distantTile);  // Distant move is invalid for swim

        assertFalse(result);
        assertEquals(0, salmon.getX()); // No cambia la posición
        assertEquals(0, salmon.getY());
        verify(salmonRepository, never()).save(salmon);
    }

    @Test
    void testSwimNonExistentSalmon() {
        when(salmonRepository.findById(1)).thenReturn(Optional.empty());

        boolean result = salmonService.swim(1, adjacentTile);

        assertFalse(result);
        verify(salmonRepository, never()).save(any());
    }

    @Test
    void testJumpValidMove() {
        when(salmonRepository.findById(1)).thenReturn(Optional.of(salmon));

        boolean result = salmonService.jump(1, distantTile);  // Distant move is valid for jump

        assertTrue(result);
        assertEquals(2, salmon.getX());
        assertEquals(0, salmon.getY());
        verify(salmonRepository, times(1)).save(salmon);
    }

    @Test
    void testJumpInvalidMove() {
        when(salmonRepository.findById(1)).thenReturn(Optional.of(salmon));

        boolean result = salmonService.jump(1, adjacentTile);  // Adjacent move is invalid for jump

        assertFalse(result);
        assertEquals(0, salmon.getX()); // No cambia la posición
        assertEquals(0, salmon.getY());
        verify(salmonRepository, never()).save(salmon);
    }

    @Test
    void testJumpNonExistentSalmon() {
        when(salmonRepository.findById(1)).thenReturn(Optional.empty());

        boolean result = salmonService.jump(1, distantTile);

        assertFalse(result);
        verify(salmonRepository, never()).save(any());
    }
} */