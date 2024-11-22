package es.us.dp1.l4_04_24_25.Upstream.tileStack;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import es.us.dp1.l4_04_24_25.Upstream.tile.Tile;

@RestController
@RequestMapping("/api/v1/tilesStack")
public class TileStackController {

    @Autowired
    private TileStackService tileStackService;

    @PostMapping("/{id}/shuffle")
    public void shuffleTiles(@PathVariable Integer id) {
        TileStack tileStack = tileStackService.getTileStackById(id);
        tileStackService.shuffleTiles(tileStack);
    }

    @GetMapping("/{id}/draw")
    public Tile TakeTile(@PathVariable Integer id) {
        TileStack tileStack = tileStackService.getTileStackById(id);
        Tile t =  tileStackService.TakeTile(tileStack);
        tileStackService.save(tileStack);
        return t;
    }
}