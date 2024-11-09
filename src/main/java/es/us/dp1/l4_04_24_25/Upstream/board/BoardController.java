package es.us.dp1.l4_04_24_25.Upstream.board;

import java.net.URI;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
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
import es.us.dp1.l4_04_24_25.Upstream.player.Player;
import es.us.dp1.l4_04_24_25.Upstream.player.PlayerService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/board")
@Tag(name = "Boards", description = "API for the management of Boards")
@SecurityRequirement(name = "bearerAuth")
public class BoardController {

    private final BoardService boardService;
    private final PlayerService playerService;

    public BoardController(BoardService boardService, PlayerService playerService){
        this.boardService = boardService;
        this.playerService = playerService;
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

    //TERMINAR
    @PostMapping()
    public ResponseEntity<Board> createBoard(@Valid @RequestBody Board b){

        
        // Guardar el nuevo campo de número de jugadores
        Board savedBoard = boardService.save(b);
        URI location = ServletUriComponentsBuilder
                    .fromCurrentRequest()
                    .path("/{id}")
                    .buildAndExpand(savedBoard.getId())
                .toUri();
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
}
