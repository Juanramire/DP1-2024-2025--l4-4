package es.us.dp1.l4_04_24_25.Upstream.tileStack;

import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.us.dp1.l4_04_24_25.Upstream.board.Board;
import es.us.dp1.l4_04_24_25.Upstream.board.BoardService;
import es.us.dp1.l4_04_24_25.Upstream.exceptions.ResourceNotFoundException;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class TileStackService  {

    
    private TileStackRepository tileStackRepository;

    private BoardService boardService;

    @Autowired
    public TileStackService(TileStackRepository tileStackRepository, BoardService boardService){
        this.tileStackRepository = tileStackRepository;
        this.boardService = boardService;

    }

    @Transactional(readOnly = true)
    public List<TileStack> getAllTileStacks(){
        return tileStackRepository.findAll();
    }

    @Transactional (readOnly = true)
    public Optional<TileStack> getTileStackById(Integer id){
        return tileStackRepository.getTileStackById(id);
    }

    @Transactional
    public TileStack save(TileStack ts){
        return tileStackRepository.save(ts);
    }

    @Transactional
    public void delete(Integer id){
        tileStackRepository.deleteById(id);
    }

    @Transactional
    public void actualizeTile(Integer boardId){
        List<TileStack> tileStack = tileStackRepository.getTileStackByBoardId(boardId);
        if (tileStack.isEmpty()) {
            throw new ResourceNotFoundException("TileStack", "id", boardId);
        }

        List<TileStack> unusedTileStacks = tileStack.stream()
        .filter(ts -> !(ts.getUsed() == true))
        .collect(Collectors.toList());

        Random random = new Random();
        int randomIndex = random.nextInt(unusedTileStacks.size());
       

        Board fichaAct = boardService.getBoardById(boardId).orElseThrow(() -> new ResourceNotFoundException("Board", "id", boardId));
        fichaAct.setTileStack(unusedTileStacks.get(randomIndex));
        boardService.save(fichaAct);

        log.info(String.format("id: %s", fichaAct.getTileStack().getId()));

    }

    @Transactional(readOnly = true)
    public TileStack getTileStackByBoardId (Integer boardId){

        return boardService.getBoardById(boardId).orElseThrow(() -> new ResourceNotFoundException("Board", "id", boardId)).getTileStack();
       
    }


    /* public void shuffleTiles(TileStack tileStack) {
        Collections.shuffle(tileStack.getTiles());
    }

    public Tile TakeTile(TileStack tileStack) {
        Tile res;
        if (tileStack.getTiles().isEmpty()) {
            throw new IllegalArgumentException("No hay losetas en la pila de losetas");
        }
        res = tileStack.getTiles().get(0);
        tileStack.getTiles().remove(0);
        return res;
        
    }   */  
}
