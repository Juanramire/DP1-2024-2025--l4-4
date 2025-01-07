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
import es.us.dp1.l4_04_24_25.Upstream.tile.TileService;
import es.us.dp1.l4_04_24_25.Upstream.tile.TileType;

@Service
public class SalmonService {

    private final SalmonRepository salmonRepository;
    private final BoardService boardService;
    private final TileService tileService;
    private final PlayerService playerService;

    @Autowired
    public SalmonService(SalmonRepository salmonRepository, BoardService boardService, TileService tileService, PlayerService playerService) {
        this.salmonRepository = salmonRepository;
        this.boardService = boardService;
        this.tileService = tileService;
        this.playerService = playerService;
    }

    @Transactional(readOnly = true)
    public List<Salmon> getAllSalmons() {
        return salmonRepository.findAll();
    }

    @Transactional
    public Salmon save(Salmon s) {
        return salmonRepository.save(s);
    }

    @Transactional
    public void delete(Integer id) {
        salmonRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public Salmon getSalmonById(Integer salmonId) {
        Optional<Salmon> salmonOptional = salmonRepository.findById(salmonId);
        return salmonOptional.orElseThrow(() -> new ResourceNotFoundException("salmon", "id", salmonId));
    }

    @Transactional(readOnly = true)
    public List<Salmon> getSalmonByBoard(Integer boardId) {
        return salmonRepository.findSalmonByBoard(boardService.getBoardById(boardId)
                .orElseThrow(() -> new ResourceNotFoundException("Board", "id", boardId)));
    }

    @Transactional
    public boolean setSwim(Salmon salmonOrigin, Tile swimDestination) {
        if (swimDestination == null) {
            System.out.println("Invalid swim destination.");
            return false; // Si la loseta de destino es inválida, no hace nada
        }

        // Actualizar la posición del salmón a la de la loseta de destino
        salmonOrigin.setX(swimDestination.getX());
        salmonOrigin.setY(swimDestination.getY());

        return true;
    }

    @Transactional
    public boolean setJump(Salmon salmonOrigin, Tile jumpDestination) {
        if (jumpDestination == null) {
            System.out.println("Invalid jump destination.");
            return false;  // Si la loseta de destino es inválida, no hace nada
        }

        // Actualizar la posición del salmón a la de la loseta de destino
        salmonOrigin.setX(jumpDestination.getX());
        salmonOrigin.setY(jumpDestination.getY());

        return true;
    }

    @Transactional
    public boolean adyacente(Salmon salmon, Tile destinationTile){
                // Comprobación de si la loseta de destino es adyacente

        boolean isAdjacent = false;
        int targetX = destinationTile.getX();
        int targetY = destinationTile.getY();
        int count = salmon.getBoard().getTileCount();
        // Los movimientos válidos son aquellos en los que las coordenadas
        // (x, y) de la loseta de destino son adyacentes a las del salmón.
        if (salmon.getY() == 1 && salmon.getX() != 11 && salmon.getX() != 12) {
            isAdjacent = ((salmon.getX() - targetX == -1 && salmon.getY() == targetY) // Movimiento horizontal
                    || (Math.abs(salmon.getY() - targetY) == 1 && salmon.getX() == targetX))
                    && count > 12; // Movimiento vertical
        } else if ((salmon.getY() == 0 || salmon.getY() == 2) && salmon.getX() == 10) {
            isAdjacent = (targetX == 11 && targetY == 1) && count > 12;
        } else if (salmon.getY() == 1 && salmon.getX() == 11) {
            isAdjacent = (targetX == 11 && targetY == 0) && count > 12;
        } else if (salmon.getY() == 0 && salmon.getX() == 11) {
            isAdjacent = (targetX == 12 && targetY == 1) && count > 12;
        } else if (salmon.getY() == 1 && salmon.getX() == 12) {
            isAdjacent = (targetX == 11 && targetY == 2) && count > 12;
        } else {
            isAdjacent = ((salmon.getX() - targetX == -1 && salmon.getY() == targetY) // Movimiento horizontal
                    || (Math.abs(salmon.getY() - targetY) == 1 && salmon.getX() - targetX == -1))
                    && count > 12; // Movimiento vertical
        }
        return isAdjacent;
    } 

    @Transactional
    public boolean canSwimToTile(Salmon salmon, Tile destinationTile) {
        // Comprobación de si la loseta de destino es adyacente
        boolean isAdjacent = adyacente(salmon, destinationTile);
        boolean isBlocked = false;
        Tile originTile = tileService.getTileByCoordenadas(salmon.getX(), salmon.getY(), salmon.getBoard().getId()); 
        if (destinationTile.getType() == TileType.BEAR && isAdjacent) {
            isBlocked = isBlockedByBear(destinationTile, salmon);
        }
        if(originTile !=null  && !isBlocked && isAdjacent){ // Si el movimiento ya no es válido no compruebo si está bloqueado
            if(originTile.getType() == TileType.BEAR){
                isBlocked = isBlockedInsedeBear(originTile, destinationTile);
            }
        }
        if (isBlocked) {
            isAdjacent = false;
        }
        return isAdjacent;
    }

    private boolean isBlockedByBear(Tile bearTile, Salmon salmon) { // Comprueba si la loseta a la que me desplazo es un
                                                                    // oso y sus troncos me impiden el paso
        int bearX = bearTile.getX();
        int bearY = bearTile.getY();
        int rotation = bearTile.getRotation(); 
        boolean isBlocked = false;
        if (rotation == 0) {
            if (bearY == salmon.getY() && bearX == salmon.getX() + 1) {
                isBlocked = true;
            } else if (bearX == salmon.getX() + 1 && bearY == salmon.getY() + 1 && bearY == 1) {
                isBlocked = true;
            } else if (bearX == salmon.getX() && bearY == salmon.getY() + 1 && bearY == 2) {
                isBlocked = true;
            }
        } else if (rotation == 60) {
            if (bearY == salmon.getY() + 1) {
                isBlocked = true;
            }
        } else if (rotation == 300) {
            if (bearY == salmon.getY() - 1) {
                isBlocked = true;
            }else if(bearY == salmon.getY() && bearX == salmon.getX() + 1){
                isBlocked = true;
            }
        } else if (rotation == 240){
            if(bearY == salmon.getY() - 1){
                isBlocked = true;
            }
        }
        return isBlocked; // Movimiento permitido
    }
    private boolean isBlockedInsedeBear(Tile bearTile, Tile destinationTile) { // Comprueba si la loseta desde la que me desplazo es un oso y sus troncos me impiden el paso
        int bearX = bearTile.getX();
        int bearY = bearTile.getY();
        int rotation = bearTile.getRotation(); 
        boolean isBlocked = false;
        if (rotation == 60) {
            if (bearY == destinationTile.getY() + 1) {
                isBlocked = true;
            }
        } else if (rotation == 120) {
            if (bearY == destinationTile.getY()) {
                isBlocked = true;
            } else if (bearX == destinationTile.getX() && bearY == destinationTile.getY() + 1 && bearY == 1) {
                isBlocked = true;
            } else if (bearX == destinationTile.getX() - 1 && bearY == destinationTile.getY() - 1 && bearY == 2) {
                isBlocked = true;
            }
        } else if (rotation == 180) {
            if (bearY == destinationTile.getY() - 1) {
                isBlocked = true;
            }else if (bearY == destinationTile.getY()) {
                isBlocked = true;
            }
        } else if (rotation == 240){
            if(bearY == destinationTile.getY() - 1){
                isBlocked = true;
            }
        }
        return isBlocked; // Movimiento permitido
    }

    public boolean canJumpToTile(Salmon salmon, Tile destinationTile) {
        // Comprobación de si la loseta de destino es adyacente
        int targetX = destinationTile.getX();
        int targetY = destinationTile.getY();
        int movement = salmon.getPlayer().getMovement();
        int count = salmon.getBoard().getTileCount();
        boolean isAdjacent;
        boolean isBlocked = false;
        Tile originTile;

        // Los movimientos válidos son aquellos en los que las coordenadas
        // (x, y) de la loseta de destino son adyacentes a las del salmón.

        boolean canJump = false;
        if ((salmon.getY() == 0 || salmon.getY() == 2) && salmon.getX() == 9) {
            canJump = false;
        } else if (salmon.getY() == 1 && salmon.getX() == 10) {
            canJump = false;
        } else {
            canJump = (((salmon.getX() - targetX == -2 && salmon.getY() == targetY) // Movimiento horizontal
                    || (Math.abs(salmon.getY() - targetY) == 2 && salmon.getX() - targetX == -1))
                    && movement % 5 != 4)
                    && count > 12; // Movimiento vertical
        }
        if(!canJump){//Comprobamos si no estas usando el salto para desplazar dos, si no si lo estas usando para saltar un tronco
            isAdjacent = adyacente(salmon, destinationTile);
            originTile = tileService.getTileByCoordenadas(salmon.getX(), salmon.getY(), salmon.getBoard().getId());
            if (destinationTile.getType() == TileType.BEAR && isAdjacent) {
                isBlocked = isBlockedByBear(destinationTile, salmon);
            }
            if(originTile !=null  && !isBlocked && isAdjacent){ // Si el movimiento ya no es válido no compruebo si está bloqueado
                if(originTile.getType() == TileType.BEAR){
                    isBlocked = isBlockedInsedeBear(originTile, destinationTile);
                }
            }
        }
        if (isBlocked) {
            canJump = true;
        }

        return canJump;
    }

    public boolean swim(Salmon salmon, Tile destinationTile) {
        int targetX = destinationTile.getX();
        int targetY = destinationTile.getY();

        Tile destino = tileService.getTileByCoordenadas(targetX, targetY, salmon.getBoard().getId());

        Tile origen = tileService.getTileByCoordenadas(salmon.getX(), salmon.getY(), salmon.getBoard().getId());

        // Verificar si el salmón puede nadar a la loseta de destino.
        if (canSwimToTile(salmon, destinationTile)) {
            Player player = salmon.getPlayer();
            Integer mult = salmon.isPair() ? 2 : 1;
            player.setPoints(player.getPoints() + mult * Tile.getPuntos(destinationTile.getX(), destinationTile.getY())
                    - mult * Tile.getPuntos(salmon.getX(), salmon.getY()));
            playerService.save(player);
            setSwim(salmon, destinationTile);
            player.setMovement(salmon.getPlayer().getMovement() + 1);

            origen.setCapacity(origen.getCapacity()+1);
            destino.setCapacity(destino.getCapacity()-1);

            salmonRepository.save(salmon);
            if (player.getMovement() % 5 == 0) {
                boardService.updateTurno(salmon.getBoard());
            }
            if (destinationTile.getType() == TileType.EAGLE) {
                destinationTile.setType(TileType.WATER); // Voltear la loseta a agua
                destinationTile.setImage("/loseta_agua.png");
                if (salmon.isPair()) {
                    salmon.setPair(false);
                    if (player.getColour().equals(Colour.RED)) {
                        salmon.setImage("/ficharoja_unico.png");
                    } else if (player.getColour().equals(Colour.GREEN)) {
                        salmon.setImage("/fichaverde_unico.png");
                    } /*
                       * else if (player.getColour().equals(Colour.PURPLE)) {
                       * salmon.setImage("/fichamorada_unico.png");
                       * } else if (player.getColour().equals(Colour.YELLOW)) {
                       * salmon.setImage("/fichaamarilla_unico.png");
                       * } else {
                       * salmon.setImage("/fichaorange_unico.png");
                       * }
                       */
                    salmonRepository.save(salmon);
                } else {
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

        Tile destino = tileService.getTileByCoordenadas(targetX, targetY, salmon.getBoard().getId());

        Tile origen = tileService.getTileByCoordenadas(salmon.getX(), salmon.getY(), salmon.getBoard().getId());

        // Verificar si el salmón puede saltar a la loseta de destino.
        if (canJumpToTile(salmon, destinationTile)) {
            Player player = salmon.getPlayer();
            Integer mult = salmon.isPair() ? 2 : 1;
            player.setPoints(player.getPoints() + mult * Tile.getPuntos(destinationTile.getX(), destinationTile.getY())
                    - mult * Tile.getPuntos(salmon.getX(), salmon.getY()));
            playerService.save(player);
            setJump(salmon, destinationTile);
            player.setMovement(salmon.getPlayer().getMovement() + 2);

            origen.setCapacity(origen.getCapacity()+1);
            destino.setCapacity(destino.getCapacity()-1);

            salmonRepository.save(salmon);

            if (player.getMovement() % 5 == 0) {
                boardService.updateTurno(salmon.getBoard());
            }

            // Regla para loseta de oso
            if (destinationTile.getType() == TileType.BEAR) {
                if (salmon.isPair()) {
                    salmon.setPair(false);
                    if (player.getColour().equals(Colour.RED)) {
                        salmon.setImage("/ficharoja_unico.png");
                    } else if (player.getColour().equals(Colour.GREEN)) {
                        salmon.setImage("/fichaverde_unico.png");
                    } /*
                       * else if (player.getColour().equals(Colour.PURPLE)) {
                       * salmon.setImage("/fichamorada_unico.png");
                       * } else if (player.getColour().equals(Colour.YELLOW)) {
                       * salmon.setImage("/fichaamarilla_unico.png");
                       * } else {
                       * salmon.setImage("/fichaorange_unico.png");
                       * }
                       */
                    salmonRepository.save(salmon);
                } else {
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
            tileService.save(destinationTile);
            return true;
        }
        return false;
    }
}