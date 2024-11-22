package es.us.dp1.l4_04_24_25.Upstream.tile;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import es.us.dp1.l4_04_24_25.Upstream.exceptions.ResourceNotFoundException;

@RestController
@RequestMapping("/api/v1/tiles")
public class TileController {
    
    private final TileService tileService;

    @Autowired
    public TileController(TileService tileService){
        this.tileService = tileService;
    }

    @GetMapping
    public List<Tile> getAllTiles(){
        return tileService.getAllTile();
    }

    @GetMapping("/{id}")
    public Tile getTileById(@PathVariable("id")Integer id){
        Tile t = tileService.getTileById(id);
        if(t == null)
            throw new ResourceNotFoundException("Tile", "id", id);
        return t;
    }

    @PostMapping
    public ResponseEntity<Tile> createTile(@RequestBody Tile tile) {
        Tile createdTile = tileService.save(tile);
        return new ResponseEntity<>(createdTile, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTile(@PathVariable("id") Integer id){
        tileService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{tileId}/move-salmon/{salmonId}")
    @ResponseStatus(HttpStatus.ACCEPTED)  // Responde con 204 No Content en caso de éxito
    public void moveSalmonToTile(
            @PathVariable Integer salmonId,  // Obtiene el ID del salmón de la URL
            @PathVariable Integer tileId     // Obtiene el ID de la loseta de la URL
    ) {
        tileService.moveSalmonToTile(salmonId, tileId); // Llama al servicio para mover el salmón
    }
}
