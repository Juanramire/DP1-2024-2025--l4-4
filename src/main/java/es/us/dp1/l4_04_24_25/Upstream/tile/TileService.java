package es.us.dp1.l4_04_24_25.Upstream.tile;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.us.dp1.l4_04_24_25.Upstream.exceptions.ResourceNotFoundException;
import es.us.dp1.l4_04_24_25.Upstream.salmon.Salmon;
import es.us.dp1.l4_04_24_25.Upstream.salmon.SalmonRepository;

@Service
public class TileService {
    
    private final TileRepository tileRepository;
    private final SalmonRepository salmonRepository;

    @Autowired
    public TileService(TileRepository tileRepository, SalmonRepository salmonRepository){
        this.tileRepository = tileRepository;
        this.salmonRepository = salmonRepository;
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

    /*Método que mueve un salmón a una loseta se complementara con el swim y jump 
    que devuelve un booleano que indicara si puedo hacer este movimiento, a implementar 
    los puntos encada ronda que dispone el player*/
    @Transactional
    public void moveSalmonToTile(Integer salmonId, Integer tileId){
        Optional<Salmon> so = salmonRepository.getSalmonById(salmonId);
        Optional<Tile> to = tileRepository.getTileById(tileId);
        if (so.isEmpty() || to.isEmpty()) {
            throw new IllegalArgumentException("Salmón o loseta no encontrados");
        }
        if(to.get().getCapacity() > to.get().getSalmons().size()){
            Tile t = to.get();
            Salmon s = so.get();
            Optional<Tile> tileWithSalmon = tileRepository.findTileBySalmonId(salmonId);
            if(tileWithSalmon.isPresent()){
                Tile tWS = tileWithSalmon.get();
                List<Salmon> ls = tWS.getSalmons(); 
                ls.removeIf(x -> x.getId().equals(salmonId)); 
                tWS.setSalmons(ls);
                save(tWS);
            }
            List<Salmon> sal = t.getSalmons();
            sal.add(s); 
            t.setSalmons(sal);
            save(t);
        }else{
            throw new IllegalArgumentException("La loseta no tiene espacio suficiente");
        }
    }
    

    @Transactional
    public Tile getTileByCoordenadas(Integer x, Integer y){
        Optional<Tile> t = tileRepository.getTileByCoordenadas(x, y);
        return t.orElseThrow(() -> new ResourceNotFoundException("No se encuentra ninguna ficha en esas coordenadas"));
    }

    @Transactional(readOnly = true)
    public List<Tile> getTilesByBoardId(Integer id){
        return tileRepository.getTilesByBoardId(id);
    }

   
}
