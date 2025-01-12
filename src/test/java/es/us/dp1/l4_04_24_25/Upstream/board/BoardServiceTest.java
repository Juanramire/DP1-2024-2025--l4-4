package es.us.dp1.l4_04_24_25.Upstream.board;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.boot.test.context.SpringBootTest;

import es.us.dp1.l4_04_24_25.Upstream.match.Match;
import es.us.dp1.l4_04_24_25.Upstream.match.MatchService;
import es.us.dp1.l4_04_24_25.Upstream.match.MatchStatus;
import es.us.dp1.l4_04_24_25.Upstream.player.Colour;
import es.us.dp1.l4_04_24_25.Upstream.player.Player;
import es.us.dp1.l4_04_24_25.Upstream.salmon.Salmon;
import es.us.dp1.l4_04_24_25.Upstream.salmon.SalmonRepository;
import es.us.dp1.l4_04_24_25.Upstream.statistics.StatisticsService;
import es.us.dp1.l4_04_24_25.Upstream.tile.Tile;
import es.us.dp1.l4_04_24_25.Upstream.tile.TileService;
import es.us.dp1.l4_04_24_25.Upstream.tile.TileType;
import es.us.dp1.l4_04_24_25.Upstream.user.User;
import es.us.dp1.l4_04_24_25.Upstream.user.UserService;

@SpringBootTest
class BoardServiceTest {

    @Mock
    private BoardRepository boardRepository;

    @Mock
    private SalmonRepository salmonRepository;

    @Mock
    private MatchService matchService;

    @Mock
    private TileService tileService;

    @Mock
    private UserService userService;

    @Mock
    private StatisticsService statisticsService;

    @InjectMocks
    private BoardService boardService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }
 @Test
    void testUpdateTurno_NormalScenarioNextTurn() {
        // Arrange
        Board board = new Board();
        board.setId(1);
        board.setTileCount(5); // tileCount <= 12
        board.setTurno(Colour.RED);

        Match match = new Match();
        match.setId(100);
        match.setStatus(MatchStatus.PLAYING);

        // Creamos jugadores
        Player playerRed = new Player();
        playerRed.setColour(Colour.RED);
        playerRed.setPoints(5);

        Player playerGreen = new Player();
        playerGreen.setColour(Colour.GREEN);
        playerGreen.setPoints(3);

        // Añadimos los jugadores a la partida
        List<Player> players = new ArrayList<>(List.of(playerRed, playerGreen));
        match.setPlayers(players);
        board.setMatch(match);

        // Creamos un salmón (de GREEN) en posición >= 0,0 y con "Tile.getPuntos() < 1" para que sea turno válido
        Salmon salmonGreen = new Salmon(0,0);
        salmonGreen.setPlayer(playerGreen);

        // Supongamos que tileService.getTileByCoordenadas(0, 0, boardId) devolverá un Tile con 0 puntos 
        Tile tile00 = new Tile();
        tile00.setType(TileType.HERON);

        when(tileService.getTileByCoordenadas(0, 0, board.getId())).thenReturn(tile00);
        // getPuntos(...) es un método estático en Tile, podemos simularlo con un 'spy' estático
        // pero para simplificar, asumimos que getPuntos(0,0) = 0 en tiempo de ejecución.

        // El repositorio devolverá la lista de salmones en el board
        when(salmonRepository.findSalmonByBoard(board)).thenReturn(List.of(salmonGreen));

        // Mock del boardRepository.save
        when(boardRepository.save(board)).thenReturn(board);

        // Act
        BoardTurnos boardTurnos = boardService.updateTurno(board);

        // Assert
        // Verificamos que ahora sea turno del GREEN (siguiente en la lista)
        assertEquals(Colour.GREEN, boardTurnos.getTurno());
        // La partida no debería haber finalizado
        assertEquals(MatchStatus.PLAYING, board.getMatch().getStatus());
        // No hay ganador todavía
        assertNull(board.getWinner());

        // Verificamos que se haya llamado a save al menos una vez al final
        verify(boardRepository, atLeastOnce()).save(board);
        // Verificamos que se haya actualizado estadísticas solo si hubiera un ganador
        verify(statisticsService, never()).updateStatistics(any(Board.class));
    }

    /**
     * Caso 2:
     * - Si board.getTileCount() > 12, se marca roundPass = true en cierto punto.
     * - Aun así, encontramos un siguiente turno válido (cambiamos turno). 
     */
    @Test
    void testUpdateTurno_RoundPassAndNextTurn() {
        // Arrange
        Board board = new Board();
        board.setTileCount(13); // > 12 => roundPass debe pasar a true en algún momento
        board.setTurno(Colour.RED);

        Match match = new Match();
        match.setId(100);
        match.setStatus(MatchStatus.PLAYING);

        Player playerRed = new Player();
        playerRed.setColour(Colour.RED);
        Player playerGreen = new Player();
        playerGreen.setColour(Colour.GREEN);

        match.setPlayers(List.of(playerRed, playerGreen));
        board.setMatch(match);

        // Creamos un salmón para GREEN
        Salmon salmonGreen = new Salmon(0,0);
        salmonGreen.setPlayer(playerGreen);

        when(salmonRepository.findSalmonByBoard(board)).thenReturn(List.of(salmonGreen));
        Tile tile00 = new Tile();
        tile00.setType(TileType.HERON);
        when(tileService.getTileByCoordenadas(0, 0, board.getId())).thenReturn(tile00);
        when(boardRepository.save(board)).thenReturn(board);

        // Act
        BoardTurnos boardTurnos = boardService.updateTurno(board);

        // Assert
        assertTrue(board.getRoundPass()); // Como tileCount > 12, roundPass = true
        assertEquals(Colour.GREEN, boardTurnos.getTurno());
        assertNull(board.getWinner());
        assertEquals(MatchStatus.PLAYING, match.getStatus());
        verify(boardRepository, atLeastOnce()).save(board);
        verify(statisticsService, never()).updateStatistics(any(Board.class));
    }

    
    @Test
    void testInitializeSalmonesWithoutExisting() {
        // Arrange
        Board board = new Board();
        board.setId(1);
        Match match = new Match();
        match.setId(1);
        board.setMatch(match);

        // Crear lista de jugadores con colores asignados manualmente
        Player player1 = new Player();
        player1.setColour(Colour.RED);
        Player player2 = new Player();
        player2.setColour(Colour.GREEN);
        List<Player> players = List.of(player1, player2);

        when(boardRepository.findSalmonsByBoardId(1)).thenReturn(new ArrayList<>());
        when(boardRepository.findById(1)).thenReturn(Optional.of(board));
        when(matchService.findPlayersByMatchId(1)).thenReturn(players);
        when(salmonRepository.save(any(Salmon.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        List<Salmon> result = boardService.initializeSalmones(1);

        // Assert
        assertEquals(8, result.size());
        verify(boardRepository, times(1)).findSalmonsByBoardId(1);
        verify(salmonRepository, times(8)).save(any(Salmon.class));
    }

    @Test
    void testInitializeSalmonesWithExisting() {
        // Arrange
        List<Salmon> existingSalmons = List.of(new Salmon(), new Salmon());
        when(boardRepository.findSalmonsByBoardId(1)).thenReturn(existingSalmons);

        // Act
        List<Salmon> result = boardService.initializeSalmones(1);

        // Assert
        assertEquals(2, result.size());
        verify(boardRepository, times(1)).findSalmonsByBoardId(1);
        verify(matchService, never()).findPlayersByMatchId(any());
    }

    @Test
void testUpdateTurnoTile_CorrectSequence() {
    // Arrange
    Board board = new Board();
    board.setId(1);

    // Creamos una partida y jugadores
    Match match = new Match();
    match.setId(100);

    Player redPlayer = new Player();
    redPlayer.setColour(Colour.RED);
    redPlayer.setMovement(5); // movimiento distinto de 0 para comprobar que se reseteará

    Player greenPlayer = new Player();
    greenPlayer.setColour(Colour.GREEN);
    greenPlayer.setMovement(3);

    // Añadimos los jugadores a la partida
    match.setPlayers(Arrays.asList(redPlayer, greenPlayer));
    board.setMatch(match);

    // Suponemos que el turno actual de loseta es RED
    board.setTurnoTile(Colour.RED);

    // Mockeamos el guardado del Board
    when(boardRepository.save(any(Board.class))).thenReturn(board);

    // Act
    BoardTurnos boardTurnos = boardService.updateTurnoTile(board);

    // Assert
    // 1. Verificamos que se haya pasado al siguiente color (GREEN) en turnoTile
    assertEquals(Colour.GREEN, board.getTurnoTile());

    // 2. Verificamos que se hayan reseteado los movimientos de los jugadores
    assertEquals(0, redPlayer.getMovement());
    assertEquals(0, greenPlayer.getMovement());

    // 3. Verificamos que BoardTurnos contenga la misma información
    //    - El turno principal no cambia en este método, solo el turnoTile
    assertEquals(board.getTurno(), boardTurnos.getTurno());
    assertEquals(board.getTurnoTile(), boardTurnos.getTurnoTile());

    // 4. Verificamos que se haya llamado a save
    verify(boardRepository, times(1)).save(board);
}

@Test
    void testHeronRule1_SalmonIsPair() {
        // Arrange
        Salmon salmon = new Salmon();
        salmon.setPair(true);

        Player player = new Player();
        player.setColour(Colour.RED);  // probamos con RED, se puede cambiar para otro color
        salmon.setPlayer(player);

        // Act
        boardService.heronRule1(salmon);

        // Assert
        // Debe haberse cambiado isPair a false
        assertFalse(salmon.isPair());
        // Verificamos que, dado el colour RED, se haya asignado la imagen ficharoja_unico.png
        assertEquals("/ficharoja_unico.png", salmon.getImage());

        // Verificamos que se haya llamado a salmonRepository.save()
        verify(salmonRepository, times(1)).save(salmon);

        // Verificamos que NO se haya llamado a salmonRepository.delete()
        verify(salmonRepository, never()).delete(any(Salmon.class));

        // Verificamos que NO se haya llamado a tileService.save() (no incrementa capacidad)
        verify(tileService, never()).save(any(Tile.class));
    }

    @Test
    void testHeronRule1_SalmonIsNotPair() {
        // Arrange
        Salmon salmon = new Salmon();
        salmon.setPair(false);

        // Asignamos coordenadas y board para simular la búsqueda de loseta
        salmon.setX(2);
        salmon.setY(3);
        Board board = new Board();
        board.setId(99);
        salmon.setBoard(board);

        // Simulamos el tile correspondiente
        Tile tile = new Tile();
        tile.setCapacity(1);

        // Configuramos mock para tileService
        when(tileService.getTileByCoordenadas(2, 3, 99)).thenReturn(tile);

        // Act
        boardService.heronRule1(salmon);

        // Assert
        // Verificamos que NO se haya hecho save del salmón
        verify(salmonRepository, never()).save(any(Salmon.class));

        // Verificamos que se haya incrementado la capacidad de la loseta
        assertEquals(2, tile.getCapacity()); // 1 + 1

        // Verificamos que se haya guardado la loseta
        verify(tileService, times(1)).save(tile);

        // Verificamos que se haya eliminado el salmón
        verify(salmonRepository, times(1)).delete(salmon);
    }

    @Test
    void testGetFriendsBoards() {
        // Arrange
        User currentUser = new User();
        currentUser.setUsername("john_doe");

        // Lista simulada de boards de amigos
        Board board1 = new Board();
        board1.setId(10);
        Board board2 = new Board();
        board2.setId(20);

        List<Board> friendsBoards = List.of(board1, board2);

        // Configuramos los mocks
        when(userService.findCurrentUser()).thenReturn(currentUser);
        when(boardRepository.findBoardsByUserFriends(currentUser)).thenReturn(friendsBoards);

        // Act
        List<Board> result = boardService.getFriendsBoards();

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals(10, result.get(0).getId());
        assertEquals(20, result.get(1).getId());

        // Verificamos que se haya llamado a los métodos esperados
        verify(userService, times(1)).findCurrentUser();
        verify(boardRepository, times(1)).findBoardsByUserFriends(currentUser);
    }

    @Test
    void testGetAllBoards() {
        // Arrange
        List<Board> boards = List.of(new Board(), new Board());
        when(boardRepository.findAll()).thenReturn(boards);

        // Act
        List<Board> result = boardService.getAllBoards();

        // Assert
        assertEquals(2, result.size());
        verify(boardRepository, times(1)).findAll();
    }

    @Test
    void testGetBoardById_Success() {
        // Arrange
        Board board = new Board();
        board.setId(1);
        when(boardRepository.findById(1)).thenReturn(Optional.of(board));

        // Act
        Optional<Board> result = boardService.getBoardById(1);

        // Assert
        assertTrue(result.isPresent());
        assertEquals(1, result.get().getId());
    }

    @Test
    void testGetBoardById_NotFound() {
        // Arrange
        when(boardRepository.findById(1)).thenReturn(Optional.empty());

        // Act
        Optional<Board> result = boardService.getBoardById(1);

        // Assert
        assertFalse(result.isPresent());
    }

    @Test
    void testSaveBoard() {
        // Arrange
        Board board = new Board();
        when(boardRepository.save(board)).thenReturn(board);

        // Act
        Board result = boardService.save(board);

        // Assert
        assertNotNull(result);
        verify(boardRepository, times(1)).save(board);
    }

    @Test
    void testDeleteBoard() {
        // Arrange
        Integer boardId = 1;

        // Act
        boardService.delete(boardId);

        // Assert
        verify(boardRepository, times(1)).deleteById(boardId);
    }

    @Test
    void testValidateTilePlacement_ValidPlacement() {
        // Arrange
        Board board = new Board();
        board.setTileCount(6);
        when(boardRepository.findById(1)).thenReturn(Optional.of(board));

        // Act & Assert
        assertDoesNotThrow(() -> boardService.validateTilePlacement(1, 3, 0));
    }

    @Test
    void testValidateTilePlacement_InvalidPlacement() {
        // Arrange
        Board board = new Board();
        board.setTileCount(6);
        when(boardRepository.findById(1)).thenReturn(Optional.of(board));

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> boardService.validateTilePlacement(1, 7, 0));
    }
    @Test
void testInitializeSalmones_BoardNotFound() {
    when(boardRepository.findById(1)).thenReturn(Optional.empty());
    assertThrows(IllegalArgumentException.class, () -> boardService.initializeSalmones(1));
}

@Test
void testInitializeSalmones_NoMatchInBoard() {
    Board board = new Board();
    board.setId(1);
    when(boardRepository.findById(1)).thenReturn(Optional.of(board));
    assertThrows(IllegalStateException.class, () -> boardService.initializeSalmones(1));
}

@Test
void testInitializeSalmones_NoPlayersInMatch() {
    Board board = new Board();
    board.setId(1);
    Match match = new Match();
    match.setId(1);
    board.setMatch(match);

    when(boardRepository.findById(1)).thenReturn(Optional.of(board));
    when(matchService.findPlayersByMatchId(1)).thenReturn(new ArrayList<>());

    assertThrows(IllegalStateException.class, () -> boardService.initializeSalmones(1));
}

@Test
void testHeronRule_NoSalmons() {
    Board board = new Board();
    when(salmonRepository.findSalmonByBoard(board)).thenReturn(new ArrayList<>());

    boardService.heronRule(board);

    verify(salmonRepository, never()).save(any());
}

@Test
void testHeronRule_NoMatchingSalmons() {
    Board board = new Board();
    board.setTurno(Colour.RED);

    Player player = new Player();
    player.setColour(Colour.GREEN); // No coincide con el turno

    Salmon salmon = new Salmon();
    salmon.setPlayer(player);

    when(salmonRepository.findSalmonByBoard(board)).thenReturn(List.of(salmon));

    boardService.heronRule(board);

    verify(salmonRepository, never()).save(any());
}
@Test
void testGetBoardByMatchId_Found() {
    Board board = new Board();
    when(boardRepository.findBoardByMatchId(1)).thenReturn(Optional.of(board));

    Optional<Board> result = boardService.getBoardByMatchId(1);

    assertTrue(result.isPresent());
    assertEquals(board, result.get());
}

@Test
void testGetBoardByMatchId_NotFound() {
    when(boardRepository.findBoardByMatchId(1)).thenReturn(Optional.empty());

    Optional<Board> result = boardService.getBoardByMatchId(1);

    assertFalse(result.isPresent());
}


}
