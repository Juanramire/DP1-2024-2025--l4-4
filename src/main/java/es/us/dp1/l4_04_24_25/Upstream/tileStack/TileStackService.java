package es.us.dp1.l4_04_24_25.Upstream.tileStack;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
    public List<TileStack> getAllTileStack(){
        return tileStackRepository.findAll();
    }

    @Transactional (readOnly = true)
    public TileStack getTileStackById(Integer id){
        Optional<TileStack> t = tileStackRepository.getTileStackById(id);
        return t.isEmpty()?null:t.get();
    }

    @Transactional
    public TileStack save(TileStack t){
        return tileStackRepository.save(t);
    }

    @Transactional
    public void delete(Integer id){
        tileStackRepository.deleteById(id);
    }


    public void shuffleTiles(TileStack tileStack) {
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
        
    }    
}
