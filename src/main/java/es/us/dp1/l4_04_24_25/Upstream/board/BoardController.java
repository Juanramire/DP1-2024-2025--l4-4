package es.us.dp1.l4_04_24_25.Upstream.board;

import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.Random;

import org.springframework.beans.BeanUtils;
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
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import es.us.dp1.l4_04_24_25.Upstream.exceptions.ResourceNotFoundException;
import es.us.dp1.l4_04_24_25.Upstream.match.Match;
import es.us.dp1.l4_04_24_25.Upstream.match.MatchService;
import es.us.dp1.l4_04_24_25.Upstream.player.Colour;
import es.us.dp1.l4_04_24_25.Upstream.player.Player;
import es.us.dp1.l4_04_24_25.Upstream.salmon.Salmon;
import es.us.dp1.l4_04_24_25.Upstream.salmon.SalmonService;
import es.us.dp1.l4_04_24_25.Upstream.tile.TileService;
import es.us.dp1.l4_04_24_25.Upstream.user.User;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/board")
@Tag(name = "Boards", description = "API for the management of Boards")
@SecurityRequirement(name = "bearerAuth")
public class BoardController {

    private final BoardService boardService;
    private final MatchService matchService;
    private final TileService tileService;
   

    @Autowired
    public BoardController(BoardService boardService, MatchService matchService, TileService tileService) {    
        this.boardService = boardService;
        this.matchService = matchService;
        this.tileService = tileService;
    }

    @GetMapping
    public List<Board> getAllBoards(){
        return boardService.getAllBoards();
    }

    @GetMapping("/{id}")
    public Board getBoardById(@PathVariable("id")Integer id){
        Optional<Board> b = boardService.getBoardById(id);
        if(!b.isPresent())
            throw new ResourceNotFoundException("Board", "id", id);
        return b.get();
    }
    
    private static final Colour[] COLOURS = {Colour.GREEN, Colour.RED, Colour.PURPLE, Colour.YELLOW, Colour.ORANGE};
    
    @PostMapping("/{id}")
    public ResponseEntity<Board> createBoard(@PathVariable("id")Integer id){
        Match currentMatch = matchService.getMatchById(id).orElseThrow(() -> new ResourceNotFoundException("match", "id", id));
        // Asignar colores a los jugadores
        List<Colour> ls = new ArrayList<>(Arrays.asList(COLOURS).subList(0, currentMatch.getPlayers().size()));
        Random number = new Random(System.nanoTime());
        for(Player p : currentMatch.getPlayers()){
            Colour cl = ls.get(number.nextInt(0, ls.size()));
            p.setColour(cl);
            ls.remove(cl);
        }
        Board board = new Board();
        board.setMatch(currentMatch);
        board.setTurno(Colour.GREEN);
        board.setTurnoTile(Colour.GREEN);
        Board savedBoard = boardService.save(board);

        boardService.initializeSalmones(savedBoard.getId());
        URI location = ServletUriComponentsBuilder
                    .fromCurrentRequest()
                    .path("/{id}")
                    .buildAndExpand(savedBoard.getId())
                .toUri();
        tileService.initializeTile(savedBoard);
        return ResponseEntity.created(location).body(savedBoard);
    }

    @PutMapping(value="/{id}")
    public ResponseEntity<Void> updateBoard(@Valid @RequestBody Board board,@PathVariable("id")Integer id){
        Board mToUpdate = getBoardById(id);
        
        // Asegurarse de copiar el número de jugadores en el objeto a actualizar
        BeanUtils.copyProperties(board, mToUpdate, "id");
        boardService.save(mToUpdate);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBoard(@PathVariable("id")Integer id){
        if(getBoardById(id)!=null) boardService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/match/{id}")
    public Board getBoardByMatchId(@PathVariable("id")Integer id){
        Optional<Board> b = boardService.getBoardByMatchId(id);
        if(!b.isPresent())
            throw new ResourceNotFoundException("Board", "match_id", id);
        return b.get();
    }

    @GetMapping("/{id}/turno")
    public Colour getTurnoByBoardId(@PathVariable("id") Integer id) {
        Board board = boardService.getBoardById(id).orElseThrow(() -> new ResourceNotFoundException("Board", "id", id));
        return board.getTurno();
    }

    @PostMapping("/{boardId}/initializeSalmones")
    public ResponseEntity<?> initializeSalmones(@PathVariable Integer boardId) {
    try {
        List<Salmon> salmons = boardService.initializeSalmones(boardId);
        return ResponseEntity.ok(salmons);
    } catch (NoSuchElementException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Board or player not found.");
    } catch (Exception e) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error initializing salmons.");
    }
    }

    @GetMapping("/{id}/tileCount")
    public int getTileCountByBoardId(@PathVariable("id") Integer id) {
        Board board = boardService.getBoardById(id).orElseThrow(() -> new ResourceNotFoundException("Board", "id", id));
        return board.getTileCount();
    }

    @PutMapping("/{id}/nextTurn")
    public ResponseEntity<BoardTurnos> nextTurn(@PathVariable("id") Integer id) {
        Board board = boardService.getBoardById(id).orElseThrow(() -> new ResourceNotFoundException("Board", "id", id));
        return new ResponseEntity<>(boardService.updateTurno(board), HttpStatus.OK);
    }

    @GetMapping("/{id}/turnoTile")
    public Colour getTurnoTileByBoardId(@PathVariable("id") Integer id) {
        Board board = boardService.getBoardById(id).orElseThrow(() -> new ResourceNotFoundException("Board", "id", id));
        return board.getTurnoTile();
    }


    @GetMapping("/{id}/winner")
    public ResponseEntity<User> getWinner (@PathVariable("id") Integer id) {
        Board board = boardService.getBoardById(id).orElseThrow(() -> new ResourceNotFoundException("Board", "id", id));
        return new ResponseEntity<>(board.getWinner(), HttpStatus.OK);
    }

}