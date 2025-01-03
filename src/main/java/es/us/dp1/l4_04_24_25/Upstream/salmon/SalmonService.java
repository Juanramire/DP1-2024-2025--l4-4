package es.us.dp1.l4_04_24_25.Upstream.salmon;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.us.dp1.l4_04_24_25.Upstream.board.BoardService;
import es.us.dp1.l4_04_24_25.Upstream.exceptions.ResourceNotFoundException;
import es.us.dp1.l4_04_24_25.Upstream.player.Colour;
import es.us.dp1.l4_04_24_25.Upstream.player.Player;
import es.us.dp1.l4_04_24_25.Upstream.player.PlayerService;
import es.us.dp1.l4_04_24_25.Upstream.tile.Tile;
import es.us.dp1.l4_04_24_25.Upstream.tile.TileRepository;
import es.us.dp1.l4_04_24_25.Upstream.tile.TileType;

@Service
public class SalmonService {

    private final SalmonRepository salmonRepository;
    private final BoardService boardService;
    private final TileRepository tileRepository;
    private final PlayerService playerService;

    @Autowired
    public SalmonService(SalmonRepository salmonRepository, BoardService boardService, TileRepository tileRepository, PlayerService playerService) {
        this.salmonRepository = salmonRepository;
        this.boardService = boardService;
        this.tileRepository = tileRepository;
        this.playerService = playerService;
    }

    @Transactional(readOnly = true)
    public List<Salmon> getAllSalmons(){
        return salmonRepository.findAll();
    }

    @Transactional
    public Salmon save(Salmon s){
        return salmonRepository.save(s);
    }

    @Transactional
    public void delete(Integer id){
        salmonRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public Salmon getSalmonById(Integer salmonId) {
        Optional<Salmon> salmonOptional = salmonRepository.findById(salmonId);
        return salmonOptional.orElseThrow(() -> new ResourceNotFoundException("salmon", "id", salmonId));
    } 

    @Transactional(readOnly = true)
    public List<Salmon> getSalmonByBoard(Integer boardId){
        return salmonRepository.findSalmonByBoard(boardService.getBoardById(boardId).orElseThrow(() -> new ResourceNotFoundException("Board", "id", boardId)));
    }

    @Transactional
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

    @Transactional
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
        int count = salmon.getBoard().getTileCount();

        // Los movimientos válidos son aquellos en los que las coordenadas
        // (x, y) de la loseta de destino son adyacentes a las del salmón.
        boolean isAdjacent = false;
        if (salmon.getY() == 1 && salmon.getX() != 11 && salmon.getX() != 12) {
            isAdjacent = ((salmon.getX() - targetX == -1 && salmon.getY() == targetY)  // Movimiento horizontal
                || (Math.abs(salmon.getY() - targetY) == 1 && salmon.getX() == targetX)) // Movimiento vertical
                && count > 12
                && destinationTile.getCapacity() > 0;
                if (destinationTile.getType() == TileType.ROCK) {
                    isAdjacent = isAdjacent && destinationTile.getCapacity() > (salmon.getBoard().getMatch().getPlayers().size()) - 
                    (salmon.getBoard().getMatch().getPlayers().size() - 1);
                    
                };           
        }else if ((salmon.getY() == 0 || salmon.getY() == 2) && salmon.getX() == 10) {
            isAdjacent = (targetX == 11 && targetY == 1) && count > 12 && destinationTile.getCapacity() > 0;
            if (destinationTile.getType() == TileType.ROCK) {
                isAdjacent = isAdjacent && destinationTile.getCapacity() > (salmon.getBoard().getMatch().getPlayers().size()) - 
                    (salmon.getBoard().getMatch().getPlayers().size() - 1);
                
            };
        }else if (salmon.getY() == 1 && salmon.getX() == 11) {
            isAdjacent = (targetX == 11 && targetY == 0) && count > 12 && destinationTile.getCapacity() > 0;
            if (destinationTile.getType() == TileType.ROCK) {
                isAdjacent = isAdjacent && destinationTile.getCapacity() > (salmon.getBoard().getMatch().getPlayers().size()) - 
                    (salmon.getBoard().getMatch().getPlayers().size() - 1);
                
            };
        }else if (salmon.getY() == 0 && salmon.getX() == 11) {
            isAdjacent = (targetX == 12 && targetY == 1) && count > 12 && destinationTile.getCapacity() > 0;
            if (destinationTile.getType() == TileType.ROCK) {
                isAdjacent = isAdjacent && destinationTile.getCapacity() > (salmon.getBoard().getMatch().getPlayers().size()) - 
                    (salmon.getBoard().getMatch().getPlayers().size() - 1);
                
            };
        }else if (salmon.getY() == 1 && salmon.getX() == 12) {
            isAdjacent = (targetX == 11 && targetY == 2) && count > 12 && destinationTile.getCapacity() > 0;
            if (destinationTile.getType() == TileType.ROCK) {
                isAdjacent = isAdjacent && destinationTile.getCapacity() > (salmon.getBoard().getMatch().getPlayers().size()) - 
                    (salmon.getBoard().getMatch().getPlayers().size() - 1);
                
            };
        }else {
            isAdjacent = ((salmon.getX() - targetX == -1 && salmon.getY() == targetY)  // Movimiento horizontal
                || (Math.abs(salmon.getY() - targetY) == 1 && salmon.getX() - targetX == -1)) // Movimiento vertical
                && count > 12
                && destinationTile.getCapacity() > 0; 
                if (destinationTile.getType() == TileType.ROCK) {
                    isAdjacent = isAdjacent && destinationTile.getCapacity() > (salmon.getBoard().getMatch().getPlayers().size()) - 
                    (salmon.getBoard().getMatch().getPlayers().size() - 1);
                    
                };          
        }

        return isAdjacent;
    }
    
    public boolean canJumpToTile(Salmon salmon, Tile destinationTile) {
        // Comprobación de si la loseta de destino es adyacente
        int targetX = destinationTile.getX();
        int targetY = destinationTile.getY();
        int movement = salmon.getPlayer().getMovement();
        int count = salmon.getBoard().getTileCount();

        // Los movimientos válidos son aquellos en los que las coordenadas
        // (x, y) de la loseta de destino son adyacentes a las del salmón.

        boolean canJump = false;
        if((salmon.getY() == 0 || salmon.getY() == 2) && salmon.getX() == 9){
            canJump = false;
        }else if(salmon.getY() == 1 && salmon.getX() == 10){
            canJump = false;
        }else{
            canJump = (((salmon.getX() - targetX == -2 && salmon.getY() == targetY)  // Movimiento horizontal
            || (Math.abs(salmon.getY() - targetY) == 2 && salmon.getX() - targetX == -1)) // Movimiento vertical
            && movement % 5 != 4)
            && count > 12
            && destinationTile.getCapacity() > 0;
            if (destinationTile.getType() == TileType.ROCK) {
                canJump = canJump && destinationTile.getCapacity() > (salmon.getBoard().getMatch().getPlayers().size()) - 
                    (salmon.getBoard().getMatch().getPlayers().size() - 1);
                
            };           
        }

        return canJump;
    }

    public boolean swim(Salmon salmon, Tile destinationTile) {
        int targetX = destinationTile.getX();
        int targetY = destinationTile.getY();

        Tile destino = getTileByCoordenadas(targetX, targetY);

        Tile origen = getTileByCoordenadas(salmon.getX(), salmon.getY());

        // Verificar si el salmón puede nadar a la loseta de destino.
        if (canSwimToTile(salmon, destinationTile)) {
            Player player = salmon.getPlayer();
            Integer mult = salmon.isPair()? 2 : 1;  
            player.setPoints(player.getPoints() + mult * Tile.getPuntos(destinationTile.getX(), destinationTile.getY())
                                        - mult*Tile.getPuntos(salmon.getX(), salmon.getY()));
            playerService.save(player);      
            setSwim(salmon, destinationTile);
            player.setMovement(salmon.getPlayer().getMovement()+1);
        
            origen.setCapacity(origen.getCapacity()+1);
            destino.setCapacity(destino.getCapacity()-1);

            salmonRepository.save(salmon);
            if(player.getMovement() % 5 == 0){
                boardService.updateTurno(salmon.getBoard());
            }
            if (destinationTile.getType() == TileType.EAGLE) {
                destinationTile.setType(TileType.WATER); // Voltear la loseta a agua
                destinationTile.setImage("/loseta_agua.png");
                if(salmon.isPair()){
                    salmon.setPair(false);
                    if (player.getColour().equals(Colour.RED)) {
                        salmon.setImage("/ficharoja_unico.png");
                    } else if (player.getColour().equals(Colour.GREEN)) {
                        salmon.setImage("/fichaverde_unico.png");
                    } /* else if (player.getColour().equals(Colour.PURPLE)) {
                        salmon.setImage("/fichamorada_unico.png");
                    } else if (player.getColour().equals(Colour.YELLOW)) {
                        salmon.setImage("/fichaamarilla_unico.png");
                    } else {
                        salmon.setImage("/fichaorange_unico.png");
                    } */
                    salmonRepository.save(salmon);
                }else{
                    delete(salmon.getId());
                }
            }
            return true;
        }
        return false;
    }
    
    public boolean jump(Salmon salmon, Tile destinationTile) {
        int targetX = destinationTile.getX();
        int targetY = destinationTile.getY();

        Tile destino = getTileByCoordenadas(targetX, targetY);

        Tile origen = getTileByCoordenadas(salmon.getX(), salmon.getY());

        // Verificar si el salmón puede saltar a la loseta de destino.
        if (canJumpToTile(salmon, destinationTile)) {
            Player player = salmon.getPlayer();
            Integer mult = salmon.isPair()? 2 : 1;  
            player.setPoints(player.getPoints() + mult * Tile.getPuntos(destinationTile.getX(), destinationTile.getY())
                                        - mult*Tile.getPuntos(salmon.getX(), salmon.getY()));
            playerService.save(player);
            setJump(salmon, destinationTile);
            player.setMovement(salmon.getPlayer().getMovement()+2);

            origen.setCapacity(origen.getCapacity()+1);
            destino.setCapacity(destino.getCapacity()-1);

            salmonRepository.save(salmon);
            
            if (player.getMovement() % 5 == 0) {
                boardService.updateTurno(salmon.getBoard());                    
            }

            // Regla para loseta de oso
            if (destinationTile.getType() == TileType.BEAR) {
                if(salmon.isPair()){
                    salmon.setPair(false);
                    if (player.getColour().equals(Colour.RED)) {
                        salmon.setImage("/ficharoja_unico.png");
                    } else if (player.getColour().equals(Colour.GREEN)) {
                        salmon.setImage("/fichaverde_unico.png");
                    } /* else if (player.getColour().equals(Colour.PURPLE)) {
                        salmon.setImage("/fichamorada_unico.png");
                    } else if (player.getColour().equals(Colour.YELLOW)) {
                        salmon.setImage("/fichaamarilla_unico.png");
                    } else {
                        salmon.setImage("/fichaorange_unico.png");
                    } */
                    salmonRepository.save(salmon);
                }else{
                    delete(salmon.getId());
                }
            }
            return true;
        }
        return false;
    }
    
    @Transactional
    public boolean updatePosition(Integer salmonId, Tile destinationTile) {
        Optional<Salmon> salmonOptional = salmonRepository.findById(salmonId);
        if (salmonOptional.isPresent()) {
            Salmon salmon = salmonOptional.get();
            salmon.setX(destinationTile.getX());
            salmon.setY(destinationTile.getY());
            salmonRepository.save(salmon);
            List<Salmon> salmons = destinationTile.getSalmons();
            salmons.add(salmon);
            destinationTile.setSalmons(salmons);
            tileRepository.save(destinationTile);
            return true;
        }
        return false;
    }
    
    @Transactional
    public Tile getTileByCoordenadas(int x, int y) {
        return tileRepository.getTileByCoordenadas(x, y)
        .orElseThrow(() -> new ResourceNotFoundException("Tile not found with coordinates: " + x + "," + y));    
    }
}