package es.us.dp1.l4_04_24_25.Upstream.salmon;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import es.us.dp1.l4_04_24_25.Upstream.exceptions.ResourceNotFoundException;
import es.us.dp1.l4_04_24_25.Upstream.tile.Tile;


@RestController
@RequestMapping("/api/v1/salmon")
public class SalmonController {

    @Autowired
    private SalmonService salmonService; 

    @GetMapping
    public List<Salmon> getAllSalmons(){
        return salmonService.getAllSalmons();
    }

    @GetMapping("/{id}")
    public Salmon getSalmonById(@PathVariable("id")Integer id){
        Salmon s = salmonService.getSalmonById(id);
        if(s == null)
            throw new ResourceNotFoundException("Salmon", "id", id);
        return s;
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSalmon(@PathVariable("id") Integer id){
        salmonService.delete(id);
        return ResponseEntity.noContent().build();
    }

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
