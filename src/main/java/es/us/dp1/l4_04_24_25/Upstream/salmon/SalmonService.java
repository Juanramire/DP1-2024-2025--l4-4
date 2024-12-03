package es.us.dp1.l4_04_24_25.Upstream.salmon;

import java.util.List;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.us.dp1.l4_04_24_25.Upstream.board.BoardService;
import es.us.dp1.l4_04_24_25.Upstream.exceptions.ResourceNotFoundException;
import es.us.dp1.l4_04_24_25.Upstream.tile.Tile;

@Service
public class SalmonService {

    private final SalmonRepository salmonRepository;
    private final BoardService boardService;

    @Autowired
    public SalmonService(SalmonRepository salmonRepository, BoardService boardService) {
        this.salmonRepository = salmonRepository;
    }

    @Transactional(readOnly = true)
    public List<Salmon> getAllSalmons(){
        return salmonRepository.findAll();
    }

    @Transactional (readOnly = true)
    public Salmon getSalmonById(Integer id){
        Optional<Salmon> s = salmonRepository.getSalmonById(id);
        return s.isEmpty()?null:s.get();
    }

    @Transactional
    public Salmon save(Salmon s){
        return salmonRepository.save(s);
    }

    @Transactional
    public void delete(Integer id){
        salmonRepository.deleteById(id);
    }

    public Salmon getSalmonById(Integer salmonId) {
        Optional<Salmon> salmonOptional = salmonRepository.findById(salmonId);
        return salmonOptional.orElseThrow(() -> new ResourceNotFoundException("salmon", "id", salmonId));
    } 

    public List<Salmon> getSalmonByBoard(Integer boardId){
        return salmonRepository.findSalmonByBoard(boardService.getBoardById(boardId).orElseThrow(() -> new ResourceNotFoundException("Board", "id", boardId)));
    }

    public boolean setSwim(Salmon salmonOrigin,Tile swimDestination) {
        if (swimDestination == null) {
            System.out.println("Invalid swim destination.");
            return false;  // Si la loseta de destino es inválida, no hace nada
        }

        // Actualizar la posición del salmón a la de la loseta de destino
        salmonOrigin.setX(swimDestination.getX());
        salmonOrigin.setY(swimDestination.getY());

        return true;  
    }

    public boolean setJump(Salmon salmonOrigin,Tile jumpDestination) {
        if (jumpDestination == null) {
            System.out.println("Invalid swim destination.");
            return false;  // Si la loseta de destino es inválida, no hace nada
        }

        // Actualizar la posición del salmón a la de la loseta de destino
        salmonOrigin.setX(jumpDestination.getX());
        salmonOrigin.setY(jumpDestination.getY());

        return true;  
    }

    public boolean canSwimToTile(Salmon salmon, Tile destinationTile) {
        // Comprobación de si la loseta de destino es adyacente
        int targetX = destinationTile.getX();
        int targetY = destinationTile.getY();

        // Los movimientos válidos son aquellos en los que las coordenadas
        // (x, y) de la loseta de destino son adyacentes a las del salmón.
        boolean isAdjacent = (Math.abs(salmon.getX()- targetX) == 1 && salmon.getY() == targetY)  // Movimiento horizontal
                || (Math.abs(salmon.getY() - targetY) == 1 && salmon.getX() == targetX);           // Movimiento vertical

        return isAdjacent;
    }
    public boolean canJumpToTile(Salmon salmon, Tile destinationTile) {
        // Comprobación de si la loseta de destino es adyacente
        int targetX = destinationTile.getX();
        int targetY = destinationTile.getY();

        // Los movimientos válidos son aquellos en los que las coordenadas
        // (x, y) de la loseta de destino son adyacentes a las del salmón.
        boolean canJump = (Math.abs(salmon.getX()- targetX) == 2 && salmon.getY() == targetY)  // Movimiento horizontal
                || (Math.abs(salmon.getY() - targetY) == 2 && salmon.getX() == targetX);           // Movimiento vertical

        return canJump;
    }

    public boolean swim(Salmon salmon, Tile destinationTile) {
            // Verificar si el salmón puede nadar a la loseta de destino.
            if (canSwimToTile(salmon, destinationTile)) {
                setSwim(salmon, destinationTile);
                salmonRepository.save(salmon);
                return true;
            }
        return false;
    }
    
    public boolean jump(Salmon salmon, Tile destinationTile) {
            // Verificar si el salmón puede saltar a la loseta de destino.
            if (canJumpToTile(salmon, destinationTile)) {
                setJump(salmon, destinationTile);
                salmonRepository.save(salmon);
                return true;
            }
        
        return false;
    }

    public boolean updatePosition(Integer salmonId, Tile destinationTile) {
        Optional<Salmon> salmonOptional = salmonRepository.findById(salmonId);
        if (salmonOptional.isPresent()) {
            Salmon salmon = salmonOptional.get();
            salmon.setX(destinationTile.getX());
            salmon.setY(destinationTile.getY());
            salmonRepository.save(salmon);
            return true;
        }
        return false;
    }
}
