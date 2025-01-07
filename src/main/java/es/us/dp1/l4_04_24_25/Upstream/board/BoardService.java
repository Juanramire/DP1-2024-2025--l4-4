package es.us.dp1.l4_04_24_25.Upstream.board;

import java.util.AbstractMap.SimpleEntry;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.us.dp1.l4_04_24_25.Upstream.exceptions.ResourceNotFoundException;
import es.us.dp1.l4_04_24_25.Upstream.match.MatchService;
import es.us.dp1.l4_04_24_25.Upstream.player.Colour;
import es.us.dp1.l4_04_24_25.Upstream.player.Player;
import es.us.dp1.l4_04_24_25.Upstream.player.PlayerService;
import es.us.dp1.l4_04_24_25.Upstream.salmon.Salmon;
import es.us.dp1.l4_04_24_25.Upstream.salmon.SalmonRepository;
import es.us.dp1.l4_04_24_25.Upstream.salmon.SalmonState;

@Service
public class BoardService {

    private BoardRepository boardRepository;
    private SalmonRepository salmonRepository;
    private MatchService matchService;

    @Autowired
    public BoardService(BoardRepository boardRepository,
            PlayerService playerService, SalmonRepository salmonRepository, MatchService matchService) {
        this.boardRepository = boardRepository;
        this.salmonRepository = salmonRepository;
        this.matchService = matchService;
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

    // inicializa los salmones en el tablero y devuelve la lista de salmones creados
    @Transactional
    public List<Salmon> initializeSalmones(Integer boardId) {
        List<Salmon> salmons = new ArrayList<>();

        // Verificar si ya existen salmones en el tablero
        if (boardRepository.findSalmonsByBoardId(boardId).isEmpty()) {
            // Obtener el tablero y jugadores asociados
            Board board = getBoardById(boardId).orElseThrow(() -> new IllegalArgumentException("Tablero no encontrado"));
            List<Player> players = matchService.findPlayersByMatchId(board.getMatch().getId());

            // Definir las posiciones iniciales
            List<SimpleEntry<Integer, Integer>> initialTiles = Arrays.asList(
                    new SimpleEntry<>(0, 0),
                    new SimpleEntry<>(1, 1),
                    new SimpleEntry<>(0, 1),
                    new SimpleEntry<>(0, 2)
            );

            // Validar jugadores y losetas iniciales
            if (players.isEmpty()) {
                throw new IllegalStateException("No hay jugadores en la partida.");
            }

            // Crear los salmones: un salmón por jugador en cada loseta inicial
            for (SimpleEntry<Integer, Integer> tileCoords : initialTiles) {
                for (Player player : players) {
                    Salmon salmon = new Salmon(tileCoords.getKey(), tileCoords.getValue());
                    salmon.setPlayer(player);
                    salmon.setPair(true);
                    salmon.setState(SalmonState.LIVE);
                    salmon.setBoard(board);

                    // Asignar imagen según el color del jugador
                    switch (player.getColour()) {
                        case RED:
                            salmon.setImage("/ficharoja.png");
                            break;
                        case GREEN:
                            salmon.setImage("/fichaverde.png");
                            break;
                        case PURPLE:
                            salmon.setImage("/fichamorada.png");
                            break;
                        case YELLOW:
                            salmon.setImage("/fichaamarilla.png");
                            break;
                        default:
                            salmon.setImage("/fichaorange.png");
                            break;
                    }

                    // Guardar el salmón y agregarlo a la lista
                    salmons.add(salmonRepository.save(salmon));
                }
            }
        }

        return salmons;
    }

    @Transactional
    public BoardTurnos updateTurno(Board board) {
        BoardTurnos boardTurnos = new BoardTurnos();
        List<Colour> ls = new ArrayList<>(Arrays.asList(Colour.values())
                .subList(0, board.getMatch().getPlayers().size()));
        board.setTurno(ls.get((ls.indexOf(board.getTurno()) + 1) % ls.size()));
        board.getMatch().getPlayers().forEach(player -> player.setMovement(0));
        boardTurnos.setTurno(board.getTurno());
        boardTurnos.setTurnoTile(board.getTurnoTile());
        boardRepository.save(board);
        return boardTurnos;
    }
    @Transactional
    public BoardTurnos updateTurnoTile(Board board) {
        BoardTurnos boardTurnos = new BoardTurnos();
        List<Colour> ls = new ArrayList<>(Arrays.asList(Colour.values())
                .subList(0, board.getMatch().getPlayers().size()));
        board.setTurnoTile(ls.get((ls.indexOf(board.getTurnoTile()) + 1) % ls.size()));
        board.getMatch().getPlayers().forEach(player -> player.setMovement(0));
        boardTurnos.setTurno(board.getTurno());
        boardTurnos.setTurnoTile(board.getTurnoTile());
        boardRepository.save(board);
        return boardTurnos;
    }
    @Transactional
    public void validateTilePlacement(Integer boardId, int x, int y) {
        Board board = getBoardById(boardId)
                .orElseThrow(() -> new ResourceNotFoundException("Board", "id", boardId));
        int tileCount = board.getTileCount();
        int setIndex; // Calcula el índice del conjunto permitido
        if (y == 1) {
            setIndex = tileCount / 3 + 2;
        } else {
            setIndex = tileCount / 3 + 1;
        }
        if (x != setIndex) {
            throw new IllegalArgumentException("Quedan posiciones por rellenar con losetas");
        }
    }
}
