package es.us.dp1.l4_04_24_25.Upstream.salmon;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import es.us.dp1.l4_04_24_25.Upstream.tile.Tile;


@RestController
@RequestMapping("/api/v1/salmon")
public class SalmonController {

    @Autowired
    private SalmonService salmonService; 

    // Endpoint para nadar
    @PostMapping("/{salmonId}/swim")
    public ResponseEntity<String> swim(@PathVariable Integer salmonId, @RequestBody Tile destinationTile) {
        boolean success = salmonService.swim(salmonId, destinationTile);
        if (success) {
            return ResponseEntity.ok("El salmón ha nadado a la nueva loseta.");
        } else {
            return ResponseEntity.badRequest().body("Movimiento de nado no permitido.");
        }
    }

    // Endpoint para saltar
    @PostMapping("/{salmonId}/jump")
    public ResponseEntity<String> jump(@PathVariable Integer salmonId, @RequestBody Tile destinationTile) {
        boolean success = salmonService.jump(salmonId, destinationTile);
        if (success) {
            return ResponseEntity.ok("El salmón ha saltado a una nueva loseta.");
        } else {
            return ResponseEntity.badRequest().body("Salto no permitido.");
        }
    }
}
