package es.us.dp1.l4_04_24_25.Upstream.board;

import java.util.List;
import java.util.Optional;
import java.util.Arrays;
import java.util.AbstractMap.SimpleEntry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import es.us.dp1.l4_04_24_25.Upstream.player.Player;
import es.us.dp1.l4_04_24_25.Upstream.player.PlayerRepository;
import es.us.dp1.l4_04_24_25.Upstream.player.PlayerService;
import es.us.dp1.l4_04_24_25.Upstream.salmon.Salmon;
import es.us.dp1.l4_04_24_25.Upstream.salmon.SalmonRepository;
import es.us.dp1.l4_04_24_25.Upstream.salmon.SalmonState;
import es.us.dp1.l4_04_24_25.Upstream.tile.Tile;
import es.us.dp1.l4_04_24_25.Upstream.tile.TileRepository;

@Service
public class BoardService {
    
    private BoardRepository boardRepository;
    private SalmonRepository salmonRepository;
    private PlayerService playerService;

    @Autowired
    public BoardService(BoardRepository boardRepository, 
    PlayerService playerService, SalmonRepository salmonRepository){
        this.boardRepository = boardRepository;
        this.salmonRepository = salmonRepository;   
        this.playerService = playerService;
    }

    @Transactional(readOnly = true)
    public List<Board> getAllBoards() {
        return boardRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Board> getBoardById(Integer id) {
        return boardRepository.findById(id);
    }

    @Transactional
    public Board save(Board board) {
        return boardRepository.save(board);
    }

    @Transactional
    public void delete(Integer id) {
        boardRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public Optional<Board> getBoardByMatchId(Integer id) {
        return boardRepository.findBoardByMatchId(id);
    }
    //inicializa los salmones en el tablero
    @Transactional(readOnly = true)
    public void initializeSalmones(Integer boardId, Integer playerId) {
        List<SimpleEntry<Integer, Integer>> initialTiles = Arrays.asList(
            new SimpleEntry<>(0, 0),
            new SimpleEntry<>(0, 1),
            new SimpleEntry<>(0, 2),
            new SimpleEntry<>(1, 1)
        );
        for (SimpleEntry<Integer, Integer> tileCoords : initialTiles) {
            Salmon salmon = new Salmon(tileCoords.getKey(), tileCoords.getValue());
            salmon.setPlayer(playerService.getPlayerById(playerId));
            salmon.setPair(true);
            salmon.setState(SalmonState.LIVE);
            salmon.setBoard(getBoardById(boardId).get());
            salmonRepository.save(salmon);
        }
    }
}

