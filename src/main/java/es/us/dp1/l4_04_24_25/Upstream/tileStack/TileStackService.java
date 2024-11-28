package es.us.dp1.l4_04_24_25.Upstream.tileStack;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.us.dp1.l4_04_24_25.Upstream.exceptions.ResourceNotFoundException;
import es.us.dp1.l4_04_24_25.Upstream.tile.Tile;

@Service
public class TileStackService {
@Autowired
    private TileStackRepository tileStackRepository;
    @Autowired
    public TileStackService(TileStackRepository tileStackRepository){
        this.tileStackRepository = tileStackRepository;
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

    @Transactional(readOnly = true)
    public TileStack getTileStackByBoardId(Integer boardId){
        List<TileStack> tileStack = tileStackRepository.getTileStackByBoardId(boardId);
        if (tileStack.isEmpty()) {
            throw new ResourceNotFoundException("TileStack", "id", boardId);
        }

        List<TileStack> unusedTileStacks = tileStack.stream()
        .filter(ts -> !(ts.getUsed() == true))
        .collect(Collectors.toList());

        Random random = new Random();
        int randomIndex = random.nextInt(unusedTileStacks.size());
        return unusedTileStacks.get(randomIndex); 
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
