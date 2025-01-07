package es.us.dp1.l4_04_24_25.Upstream.salmon;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import es.us.dp1.l4_04_24_25.Upstream.tile.Coordenadas;
import es.us.dp1.l4_04_24_25.Upstream.tile.Tile;
import es.us.dp1.l4_04_24_25.Upstream.tile.TileService;


@RestController
@RequestMapping("/api/v1/salmon")
public class SalmonController {


    private final SalmonService salmonService; 
    private final TileService tileService;

    @Autowired
    public SalmonController(SalmonService salmonService, TileService tileService) {
        this.salmonService = salmonService;
        this.tileService = tileService;
    }

   /*  // Endpoint para nadar
    @PutMapping("/{salmonId}/swim")
    public ResponseEntity<String> swim(@PathVariable Integer salmonId, @RequestBody Tile destinationTile) {
        boolean success = salmonService.swim(salmonId, destinationTile);
        if (success) {
            return ResponseEntity.ok("El salmón ha nadado a la nueva loseta.");
        } else {
            return ResponseEntity.badRequest().body("Movimiento de nado no permitido.");
        }
    }
    // Endpoint para saltar
    @PutMapping("/{salmonId}/jump")
    public ResponseEntity<String> jump(@PathVariable Integer salmonId, @RequestBody Coordenadas destinationTile) {
        
        boolean success = salmonService.jump(salmonId, destinationTile);
        if (success) {
            return ResponseEntity.ok("El salmón ha saltado a una nueva loseta.");
        } else {
            return ResponseEntity.badRequest().body("Salto no permitido.");
        }
    } */

    @PutMapping("/{salmonId}/move")
    public ResponseEntity<String> move(@PathVariable Integer salmonId, @RequestBody Coordenadas destinationTile) {
        Salmon salmon = salmonService.getSalmonById(salmonId);
        Tile tile = tileService.getTileByCoordenadas(destinationTile.getX(), destinationTile.getY(), salmon.getBoard().getId());

        if (salmonService.canSwimToTile(salmon, tile)) {
            salmonService.swim(salmon, tile);
            boolean success = salmonService.updatePosition(salmonId, tile);
            return ResponseEntity.ok("El salmón se ha movido a una nueva loseta." + success);
        } else if(salmonService.canJumpToTile(salmon, tile)) {
            salmonService.jump(salmon, tile);
            boolean success = salmonService.updatePosition(salmonId, tile);
            return ResponseEntity.ok("El salmón se ha movido a una nueva loseta." + success);
        } else {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Movimiento no permitido.");       
        }  
        
    }

    @GetMapping("/{board}")
    public ResponseEntity<List<Salmon>> getSalmonByBoard(@PathVariable Integer board) {
        return ResponseEntity.ok(salmonService.getSalmonByBoard(board));
    }

    /* @PutMapping("/{boardId}/heronRule")
    public ResponseEntity<String> applyHeronRule(@PathVariable Integer boardId) {
        salmonService.heronRule(boardId);
        return ResponseEntity.ok("Heron rule applied successfully.");
    } */

    /* // Endpoint para actualizar la posición del salmón en una loseta
    @PutMapping("/{salmonId}/updatePosition")
    public ResponseEntity<String> updatePosition(@PathVariable Integer salmonId, @RequestBody Coordenadas destinationTile) {
        Tile tile = salmonService.getTileByCoordenadas(destinationTile.getX(), destinationTile.getY());
        boolean success = salmonService.updatePosition(salmonId, tile);
        if (success) {
            return ResponseEntity.ok("La posición del salmón ha sido actualizada.");
        } else {
            return ResponseEntity.badRequest().body("Actualización de posición no permitida.");
        }
    } */
}