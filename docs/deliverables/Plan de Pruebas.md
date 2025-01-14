# Plan de Pruebas

## 1. Introducción

Este documento describe el plan de pruebas para el proyecto **Upstream** desarrollado en el marco de la asignatura **Diseño y Pruebas 1** por el grupo **L4-4**. El objetivo del plan de pruebas es garantizar que el software desarrollado cumple con los requisitos especificados en las historias de usuario y que se han realizado las pruebas necesarias para validar su funcionamiento.

## 2. Alcance

El alcance de este plan de pruebas incluye:

- Pruebas unitarias.
  - Pruebas unitarias de backend incluyendo pruebas servicios o repositorios
  - Pruebas unitarias de frontend: pruebas de las funciones javascript creadas en frontend.
  - Pruebas unitarias de interfaz de usuario. Usan la interfaz de  usuario de nuestros componentes frontend.
- Pruebas de integración.  En nuestro caso principalmente son pruebas de controladores.

## 3. Estrategia de Pruebas

### 3.1 Tipos de Pruebas

#### 3.1.1 Pruebas Unitarias
Las pruebas unitarias se realizarán para verificar el correcto funcionamiento de los componentes individuales del software. Se utilizarán herramientas de automatización de pruebas como **JUnit** en background y .

#### 3.1.2 Pruebas de Integración
Las pruebas de integración se enfocarán en evaluar la interacción entre los distintos módulos o componentes del sistema, nosotros las realizaremos a nivel de API, probando nuestros controladores Spring.

## 4. Herramientas y Entorno de Pruebas

### 4.1 Herramientas
- **Maven**: Gestión de dependencias y ejecución de las pruebas.
- **JUnit**: Framework de pruebas unitarias.
- **Jacoco**: Generación de informes de cobertura de código.
- **Jest**: Framework para pruebas unitarias en javascript.
- **React-test**: Liberaría para la creación de pruebas unitarias de componentes React.

### 4.2 Entorno de Pruebas
Las pruebas se ejecutarán en el entorno de desarrollo y, eventualmente, en el entorno de pruebas del servidor de integración continua.

## 5. Planificación de Pruebas

### 5.1 Cobertura de Pruebas

El informe de cobertura de pruebas se puede consultar [aquí](
https://html-preview.github.io/?url=https://raw.githubusercontent.com/gii-is-DP1/group-project-seed/main/target/site/jacoco/index.html).

### 5.2 Matriz de Trazabilidad

| Historia de Usuario | Prueba | Descripción | Estado |Tipo |
|---------------------|--------|-------------|--------|--------|
| HU-17: Gestión de logros | [UTB-1:testGetAchievement](\src\test\java\es\us\dp1\l4_04_24_25\Upstream\statistic\AchievementServiceTest.java) | Verifica que recoge todos los logros creados. | Implementada | Unitaria en backend|
| HU-17: Gestión de logros | [UTB-2:testGetById_Success](\src\test\java\es\us\dp1\l4_04_24_25\Upstream\statistic\AchievementServiceTest.java) | Verifica coge un logro por la id correctamente. | Implementada |Unitaria en backend |
| HU-18: Crear/Modificar Logros | [UTB-3:testSaveAchievement_Valid](\src\test\java\es\us\dp1\l4_04_24_25\Upstream\statistic\AchievementServiceTest.java) | Verifica que cuando se se crea un nuevo logro se guarde correctamente. | Implementada | Unitaria en backend |
| HU-19:Gestión de logros | [UTB-4:testDeleteAchievementById](\src\test\java\es\us\dp1\l4_04_24_25\Upstream\statistic\AchievementServiceTest.java) | Verifica que se borre el logro asociado a un id correctamente. | Implementada |Unitaria en backend |
| HU-07: Crear partida | [UTB-5:serviceCreated](\src\test\java\es\us\dp1\l4_04_24_25\Upstream\match\MatchServiceTest.java) | Verifica que la partida se crea correctamente con los jugadores. | Implementada | Unitaria en backend|
| HU-11: Mover ficha | [UTB-6:testSwimValidMove](\src\test\java\es\us\dp1\l4_04_24_25\Upstream\Salmon\SalmonServiceTest.java) | Verifica el jugador realiza un movimiento de nado válido. | Implementada |Unitaria en backend |
| HU-11: Mover ficha | [UTB-7:testJumpValidMove](\src\test\java\es\us\dp1\l4_04_24_25\Upstream\Salmon\SalmonServiceTest.java) | Verifica el jugador realiza un movimiento de salto válido. | Implementada |Unitaria en backend |
| HU-23: Visualización de fichas en el tablero | [UTB-8:testMoveSalmonToTile](\src\test\java\es\us\dp1\l4_04_24_25\Upstream\Tile\TileServiceTest.java) | Verifica las fichas que se encuentran en la loseta se guarden correctamente. | Implementada | Unitaria en backend |
| HU-26: Colocar loseta | [UTB-9:testSaveTile](\src\test\java\es\us\dp1\l4_04_24_25\Upstream\Tile\TileServiceTest.java) | Verifica que seguarde la loseta colocada correctamente. | Implementada |Unitaria en backend |
| HU-10: Ver la lista de partidas disponibles | [UTB-10:testGetAllMatches](\src\test\java\es\us\dp1\l4_04_24_25\Upstream\match\MatchServiceTest.java) | Verifica que se obtiene correctamente la lista de partidas disponibles. | Implementada | Unitaria en backend |
| HU-09: Crear partida | [UTB-11:testSaveMatch](\src\test\java\es\us\dp1\l4_04_24_25\Upstream\match\MatchServiceTest.java) | Verifica que se guarda una partida correctamente al crearla. | Implementada | Unitaria en backend |
| HU-08: Borrar partida | [UTB-12:testDeleteMatch](\src\test\java\es\us\dp1\l4_04_24_25\Upstream\match\MatchServiceTest.java) | Verifica que una partida puede eliminarse correctamente. | Implementada | Unitaria en backend |
| HU-07: Editar partida | [UTB-13:testGetMatchById](\src\test\java\es\us\dp1\l4_04_24_25\Upstream\match\MatchServiceTest.java) | Verifica que se puede obtener una partida específica para su edición. | Implementada | Unitaria en backend |
| HU-06: Unirse a una partida | [UTB-14:testAddPlayerToMatch_ThrowsExceptionWhenMatchFull](\src\test\java\es\us\dp1\l4_04_24_25\Upstream\match\MatchServiceTest.java) | Verifica que no se puede añadir jugadores a una partida llena. | Implementada | Unitaria en backend |
| HU-11: Ver número de jugadores en la partida | [UTB-15:testFindPlayersByMatchId](\src\test\java\es\us\dp1\l4_04_24_25\Upstream\match\MatchServiceTest.java) | Verifica que se pueden listar los jugadores de una partida por su ID. | Implementada | Unitaria en backend |
| HU-11: Ver número de jugadores en la partida | [UTB-16:testAddPlayer](\src\test\java\es\us\dp1\l4_04_24_25\Upstream\match\MatchServiceTest.java) | Verifica que se puede añadir un jugador a la lista de una partida. | Implementada | Unitaria en backend |
| HU-09: Crear partida | [UTB-17:testGetMatchByName](\src\test\java\es\us\dp1\l4_04_24_25\Upstream\match\MatchServiceTest.java) | Verifica que se puede buscar una partida creada por su nombre. | Implementada | Unitaria en backend |
| HU-14: Visualización del botón play | [UTB-18:testGetMatchStatus](\src\test\java\es\us\dp1\l4_04_24_25\Upstream\match\MatchServiceTest.java) | Verifica que se puede obtener el estado de la partida (activa o no). | Implementada | Unitaria en backend |
| HU-14: Visualización del botón play | [UTB-19:testGetMatchStatus_NoBoard](\src\test\java\es\us\dp1\l4_04_24_25\Upstream\match\MatchServiceTest.java) | Verifica que el estado de la partida es inactivo si no tiene un tablero asociado. | Implementada | Unitaria en backend |
| HU-10: Ver la lista de tableros disponibles | [UTB-20:testGetAllBoards](\src\test\java\es\us\dp1\l4_04_24_25\Upstream\board\BoardServiceTest.java) | Verifica que se obtienen todos los tableros disponibles. | Implementada | Unitaria en backend |
| HU-26: Visualización de las fichas en el tablero | [UTB-21:testGetBoardById](\src\test\java\es\us\dp1\l4_04_24_25\Upstream\board\BoardServiceTest.java) | Verifica que se obtiene correctamente un tablero por su ID. | Implementada | Unitaria en backend |
| HU-26: Visualización de las fichas en el tablero | [UTB-22:testGetBoardByIdNotFound](\src\test\java\es\us\dp1\l4_04_24_25\Upstream\board\BoardServiceTest.java) | Verifica que no se encuentra un tablero si su ID no existe. | Implementada | Unitaria en backend |
| HU-26: Crear tableros | [UTB-23:testCreateBoard](\src\test\java\es\us\dp1\l4_04_24_25\Upstream\board\BoardServiceTest.java) | Verifica que se puede crear un tablero asociado a una partida. | Implementada | Unitaria en backend |
| HU-26: Actualizar tablero | [UTB-24:testUpdateBoard](\src\test\java\es\us\dp1\l4_04_24_25\Upstream\board\BoardServiceTest.java) | Verifica que se puede actualizar un tablero correctamente. | Implementada | Unitaria en backend |
| HU-26: Borrar tableros | [UTB-25:testDeleteBoard](\src\test\java\es\us\dp1\l4_04_24_25\Upstream\board\BoardServiceTest.java) | Verifica que se puede borrar un tablero por su ID. | Implementada | Unitaria en backend |
| HU-29: Colocar loseta | [UTB-26:testGetTileCountByBoardId](\src\test\java\es\us\dp1\l4_04_24_25\Upstream\board\BoardServiceTest.java) | Verifica que se obtenga el conteo de losetas en un tablero. | Implementada | Unitaria en backend |
| HU-11: Mover ficha | [UTB-27:testInitializeSalmones](\src\test\java\es\us\dp1\l4_04_24_25\Upstream\board\BoardServiceTest.java) | Verifica que los salmones se inicialicen correctamente en el tablero. | Implementada | Unitaria en backend |
| HU-13: Invitar amigos a mi partida | [UTB-28:testGetFriendsBoards](\src\test\java\es\us\dp1\l4_04_24_25\Upstream\board\BoardServiceTest.java) | Verifica que se obtengan los tableros de amigos. | Implementada | Unitaria en backend |
| HU-32: Abrir chat | [UTB-29:testSendMessageToChat](\src\test\java\es\us\dp1\l4_04_24_25\Upstream\board\BoardServiceTest.java) | Verifica que se pueda enviar un mensaje al chat del tablero. | Implementada | Unitaria en backend |
| HU-32: Abrir chat | [UTB-30:testGetChatMessages](\src\test\java\es\us\dp1\l4_04_24_25\Upstream\board\BoardServiceTest.java) | Verifica que se obtengan los mensajes del chat de un tablero. | Implementada | Unitaria en backend |
| HU-10: Ver la lista de tableros disponibles | [UTB-27:getAllBoards](\src\test\java\es\us\dp1\l4_04_24_25\Upstream\board\BoardServiceTest.java) | Verifica que se obtienen todos los tableros disponibles. | Implementada | Unitaria en backend |
| HU-26: Visualización de las fichas en el tablero | [UTB-28:getBoardById_WhenExists](\src\test\java\es\us\dp1\l4_04_24_25\Upstream\board\BoardServiceTest.java) | Verifica que se obtiene un tablero existente por su ID. | Implementada | Unitaria en backend |
| HU-26: Visualización de las fichas en el tablero | [UTB-29:getBoardById_WhenNotExists](\src\test\java\es\us\dp1\l4_04_24_25\Upstream\board\BoardServiceTest.java) | Verifica que no se encuentra un tablero si su ID no existe. | Implementada | Unitaria en backend |
| HU-26: Crear tableros | [UTB-30:saveBoard](\src\test\java\es\us\dp1\l4_04_24_25\Upstream\board\BoardServiceTest.java) | Verifica que se puede guardar un nuevo tablero. | Implementada | Unitaria en backend |
| HU-26: Borrar tableros | [UTB-31:deleteBoard](\src\test\java\es\us\dp1\l4_04_24_25\Upstream\board\BoardServiceTest.java) | Verifica que se puede eliminar un tablero por su ID. | Implementada | Unitaria en backend |
| HU-26: Actualizar turno de loseta | [UTB-32:updateTurnoTile_ShouldUpdateTurnoTile](\src\test\java\es\us\dp1\l4_04_24_25\Upstream\board\BoardServiceTest.java) | Verifica que se actualiza correctamente el turno de la loseta. | Implementada | Unitaria en backend |
| HU-29: Validar colocación de loseta | [UTB-33:validateTilePlacement](\src\test\java\es\us\dp1\l4_04_24_25\Upstream\board\BoardServiceTest.java) | Verifica que se valida correctamente la colocación de las losetas en el tablero. | Implementada | Unitaria en backend |

### 5.3 Matriz de Trazabilidad entre Pruebas e Historias de Usuario

| Prueba                                     | HU-01 | HU-02 | HU-03 | HU-04 | HU-05 | HU-06 | HU-07 | HU-08 | HU-09 | HU-10 | HU-11 | HU-12 | HU-13 | HU-14 | HU-15 | HU-16 | HU-17 | HU-18 | HU-19 | HU-20 | HU-21 | HU-22 | HU-23 | HU-24 | HU-25 | HU-26 | HU-27 | HU-28 | HU-29 | HU-30 |
|--------------------------------------------|-------|-------|-------|-------|-------|-------|-------|-------|-------|-------|-------|-------|-------|-------|-------|-------|-------|-------|-------|-------|-------|-------|-------|-------|-------|-------|-------|-------|-------|-------|
| UTB-:testGetAllBoard                       |   X   |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |   X   |       |       |       |       |       |       |       |       |       |       |       |       |       |
| UTB-:testGetBoardById                      |       |   X   |       |       |       |       |       |       |       |       |       |       |       |       |       |       |   X   |       |       |       |       |       |       |       |       |       |       |       |       |       |
| UTB-:testGetBoardByIdNotFound              |       |       |   X   |       |       |       |       |       |       |       |       |       |       |       |       |       |       |   X   |       |       |       |       |       |       |       |       |       |       |       |       |
| UTB-:testCreateBoard                       |       |       |       |   X   |       |       |       |       |       |       |       |       |       |       |       |       |       |       |   X   |       |       |       |       |       |       |       |       |       |       |       |
| UTB-:testUpdateBoard                       |       |       |       |       |   X   |       |   X   |       |       |       |       |       |       |       |       |       |       |       |       |   X   |       |       |       |       |       |       |       |       |       |       |
| UTB-:testDeleteBoard                       |       |       |       |       |       |   X   |       |   X   |       |       |       |       |       |       |       |       |       |       |       |       |   X   |       |       |       |       |       |       |       |       |       |
| UTB-:testGetBoardByMatchId                 |       |       |       |       |       |       |       |       |   X   |       |   X   |       |       |       |       |       |       |       |       |       |       |   X   |       |       |       |       |       |       |       |       |
| UTB-:testInitializeSalmones                |       |       |       |       |       |       |       |       |       |   X   |       |   X   |       |       |       |       |       |       |       |       |       |       |   X   |       |       |       |       |       |       |       |
| UTB-:testGetWinner                         |       |       |       |       |       |       |       |       |       |       |       |       |   X   |       |       |       |       |       |       |       |       |       |       |   X   |       |       |       |       |       |       |
| UTB-:testSendMessageToChat                 |       |       |       |       |       |       |       |       |       |       |       |       |       |   X   |       |       |       |       |       |       |       |       |       |       |   X   |       |       |       |       |       |
| UTB-:testGetChatMessages                   |       |       |       |       |       |       |       |       |       |       |       |       |       |       |   X   |       |       |       |       |       |       |       |       |       |       |   X   |       |       |       |       |
| UTB-:testGetFriendsBoards                  |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |   X   |       |       |       |       |       |       |       |       |       |       |   X   |       |       |       |
| UTB-:validateTilePlacement_WhenBoardDoesNotExist |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |   X   |       |       |
| UTB-:validateTilePlacement_WhenXDoesNotMatchSetIndex |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |   X   |       |
| UTB-:validateTilePlacement                 |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |   X   |
|UTB-:testSaveMessage                        |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |   X   |
|UTB-:testGetMessagesByBoard                 |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |   X   |
|UTB-:testGetMessagesByPlayer                |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |   X   |
|UTB-:testCreateChatForBoard                 |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |   X   |
|UTB-:testDelete                             |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |   X   |
|UTB-:testAddFriendInvitation                |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |   X   |
|UTB-:testDeleteFriendInvitation             |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |   X   |
|UTB-:testRemoveFriendSuccess                |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |   X   |
|UTB-:testRemoveFriendFailure                |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |   X   |
|UTB-:testGetFriends                         |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |   X   |
|UTB-:testGetInvitations                     |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |   X   |
|UTB-:testCreateReq                          |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |   X   |
|UTB-:testCreateMatchReq                     |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |   X   |
|UTB-:testAddMatchInvitation                 |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |   X   |
|UTB-:testDeleteMatchInvitation              |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |   X   |
|UTB-:testFindUserById                       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |   X   |
|UTB-:testFindUserByUsername                 |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |   X   |
|UTB-:testAddFriend                          |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |   X   |
|UTB-:testRemoveFriend                       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |   X   |
|UTB-:testCreateRequest                      |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |   X   |
|UTB-:testFindFriends                        |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |   X   |
|UTB-:testFindInvitations                    |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |   X   |
|UTB-:testAcceptInvitation                   |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |   X   |
|UTB-:testDeclineInvitation                  |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |   X   |
|UTB-:testFindMatchInvitations               |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |   X   |
|UTB-:testAcceptMatchInvitation              |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |   X   |
|UTB-:testDeclineMatchInvitation             |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |   X   |
|UTB-:testCreateMatchRequest                 |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |   X   |
|UTB-:testDelete                             |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |       |   X   |



## 6. Criterios de Aceptación

- Todas las pruebas unitarias deben pasar con éxito antes de la entrega final del proyecto.
- La cobertura de código debe ser al menos del 70%.
- No debe haber fallos críticos en las pruebas de integración y en la funcionalidad.

## 7. Conclusión

Este plan de pruebas establece la estructura y los criterios para asegurar la calidad del software desarrollado. Es responsabilidad del equipo de desarrollo y pruebas seguir este plan para garantizar la entrega de un producto funcional y libre de errores.
