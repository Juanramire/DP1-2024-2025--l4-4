package es.us.dp1.l4_04_24_25.Upstream.tile;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TileService {

    private final TileRepository tileRepository;

    @Autowired
    public TileService(TileRepository tileRepository){
        this.tileRepository = tileRepository;
    }

    @Transactional(readOnly = true)
    public List<Tile> getAllTile(){
        return tileRepository.findAll();
    }

    @Transactional (readOnly = true)
    public Tile getTileById(Integer id){
        Optional<Tile> t = tileRepository.getTileById(id);
        return t.isEmpty()?null:t.get();
    }

    @Transactional
    public Tile save(Tile t){
        return tileRepository.save(t);
    }

    @Transactional
    public void delete(Integer id){
        tileRepository.deleteById(id);
    }

    /* @Transactional
    public void moveSalmonToTile(Integer salmonId, Integer tileId){
        Salmon s = salmonRepository.getSalmonById(salmonId);
        Tile t = tileRepository.getTileById(tileId);
        List<Tile> tiles = tileRepository.findAll();
        Optional<Tile> tileWithSalmon = tiles.stream()
                                     .filter(x -> x.getSalmon() != null && x.getSalmon().getId() == salmonId)
                                     .findFirst();
        if(tileWithSalmon.isPresent()){
            List<Salmon> ls = tileWithSalmon.get().getSalmon(); 
            ls.removeIf(x -> x.getId() == salmonId); 
            tileWithSalmon.get().setSalmon(ls);
            save(tileWithSalmon.get());
        }
        List<Salmon> sal = t.getSalmon();
        sal.add(s);
        t.setSalmon(sal);
        save(t);
    }  */
    
}
