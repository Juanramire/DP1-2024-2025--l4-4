package es.us.dp1.l4_04_24_25.Upstream.salmon;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import es.us.dp1.l4_04_24_25.Upstream.tile.Tile;
import java.util.Optional;

@Service
public class SalmonService {

    private final SalmonRepository salmonRepository;

    @Autowired
    public SalmonService(SalmonRepository salmonRepository) {
        this.salmonRepository = salmonRepository;
    }

    public boolean swim(Long salmonId, Tile destinationTile) {
        Optional<Salmon> salmonOptional = salmonRepository.findById(salmonId);
        if (salmonOptional.isPresent()) {
            Salmon salmon = salmonOptional.get();

            // Lógica de negocio para verificar si el salmón puede nadar a la loseta de destino.
            if (canMoveToTile(salmon, destinationTile)) {
                salmon.swim(destinationTile);
                salmonRepository.save(salmon);
                return true;
            }
        }
        return false;
    }
    public boolean jump(Long salmonId, Tile destinationTile) {
        Optional<Salmon> salmonOptional = salmonRepository.findById(salmonId);
        if (salmonOptional.isPresent()) {
            Salmon salmon = salmonOptional.get();

            // Lógica de negocio para verificar si el salmón puede saltar a la loseta de destino.
            if (canJumpToTile(salmon, destinationTile)) {
                salmon.jump(destinationTile);
                salmonRepository.save(salmon);
                return true;
            }
        }
        return false;
    }
    private boolean canMoveToTile(Salmon salmon, Tile destinationTile) {
        // Añadir aquí la lógica para determinar si el movimiento es válido.
        // Por ejemplo: ¿está la loseta adyacente a la posición actual del salmón?
        return true; // Placeholder, modificar según lógica del juego.
    }
    private boolean canJumpToTile(Salmon salmon, Tile destinationTile) {
        // Añadir aquí la lógica para determinar si el salto es válido.
        // Por ejemplo: ¿está la loseta a una distancia de salto permitida?
        return true; // Placeholder, modificar según lógica del juego.
    }
}
