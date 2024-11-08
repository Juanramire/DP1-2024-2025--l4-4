package es.us.dp1.l4_04_24_25.Upstream.tile;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TileService {
    /*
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

   /*  @Transactional
    public void moveSalmonToTile(Integer salmonId, Integer tileId){
        Optional<Salmon> so = salmonRepository.getSalmonById(salmonId);
        Optional<Tile> to = tileRepository.getTileById(tileId);
        if (so.isEmpty() || to.isEmpty()) {
            throw new IllegalArgumentException("Salmón o loseta no encontrados");
        }
        if(to.get().getCapacity() > to.get().getSalmon().size()){
            Tile t = to.get();
            Salmon s = so.get();
            List<Tile> tiles = tileRepository.findAll();
            Optional<Tile> tileWithSalmon = tileRepository.findTileBySalmonId(salmonId);
            if(tileWithSalmon.isPresent()){
                Tile tWS = tileWithSalmon.get();
                List<Salmon> ls = tWS.getSalmon(); 
                ls.removeIf(x -> x.getId().equals(salmonId)); 
                tWS.setSalmon(ls);
                save(tWS);
            }
            List<Salmon> sal = t.getSalmon();
            sal.add(s); 
            t.setSalmon(sal);
            save(t);
        }else{
            throw new IllegalArgumentException("La loseta no tienen ");
        }
    }  */
    
}
