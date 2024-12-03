package es.us.dp1.l4_04_24_25.Upstream.tile;

import java.net.URI;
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
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import es.us.dp1.l4_04_24_25.Upstream.board.Board;
import es.us.dp1.l4_04_24_25.Upstream.board.BoardService;
import es.us.dp1.l4_04_24_25.Upstream.exceptions.ResourceNotFoundException;
import es.us.dp1.l4_04_24_25.Upstream.tileStack.TileStackService;

@RestController
@RequestMapping("/api/v1/tile")
public class TileController {
    
    private final TileService tileService;
    private final BoardService  boardService;
    private final TileStackService tileStackService;


    @Autowired
    public TileController(TileService tileService, BoardService boardService, TileStackService tileStackService){
        this.tileService = tileService;
        this.boardService = boardService;
        this.tileStackService = tileStackService;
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
    
    @PostMapping("/{id}")
    public ResponseEntity<Tile> createTile(@PathVariable("id")Integer id, @RequestBody Tile tileRequest) {
        Board currentBoard = boardService.getBoardById(id).orElseThrow(() -> new ResourceNotFoundException("Board", "id", id));

        boardService.validateTilePlacement(id, tileRequest.getX(), tileRequest.getY());
        
        Tile tile = new Tile();
        tile.setTileStack(tileRequest.getTileStack());
        tile.setCapacity(tileRequest.getCapacity());
        tile.setImage(tileRequest.getImage());
        tile.setType(tileRequest.getType());
        tile.setBoard(currentBoard);
        tile.setX(tileRequest.getX());
        tile.setY(tileRequest.getY());

        currentBoard.setTileCount(currentBoard.getTileCount() + 1);
        if(currentBoard.getTileCount()>12){
            if (currentBoard.getTileCount()%3 == 0 && currentBoard.getTileCount()>12) {
                currentBoard.setTurno((currentBoard.getTurno() + 1) % currentBoard.getMatch().getPlayers().size());
            }
        }else{
            currentBoard.setTurno((currentBoard.getTurno() + 1) % currentBoard.getMatch().getPlayers().size());
        }
        tileRequest.getTileStack().setUsed(true);
        boardService.save(currentBoard);

        Tile savedTile = tileService.save(tile);
        URI location = ServletUriComponentsBuilder
                    .fromCurrentRequest()
                    .path("/{id}")
                    .buildAndExpand(savedTile.getId())
                .toUri();

        tileStackService.actualizeTile(id);
        
        return ResponseEntity.created(location).body(savedTile);    
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTile(@PathVariable("id") Integer id){
        tileService.delete(id);
        return ResponseEntity.noContent().build();
    }

   /*  @PutMapping("/{tileId}/move-salmon/{salmonId}")
    @ResponseStatus(HttpStatus.ACCEPTED)  // Responde con 204 No Content en caso de éxito
    public void moveSalmonToTile(
            @PathVariable Integer salmonId,  // Obtiene el ID del salmón de la URL
            @PathVariable Integer tileId     // Obtiene el ID de la loseta de la URL
    ) {
        tileService.moveSalmonToTile(salmonId, tileId); // Llama al servicio para mover el salmón
    }  */

    @GetMapping("/board/{id}")
    public List<Tile> getTilesByBoardId(@PathVariable("id") Integer id){
        return tileService.getTilesByBoardId(id);
    }
}