package es.us.dp1.l4_04_24_25.Upstream.tile;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import es.us.dp1.l4_04_24_25.Upstream.exceptions.ResourceNotFoundException;

@RestController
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

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTile(@PathVariable("id") Integer id){
        tileService.delete(id);
        return ResponseEntity.noContent().build();
    }

    
    
}
