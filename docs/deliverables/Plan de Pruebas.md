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

### 5.3 Matriz de Trazabilidad entre Pruebas e Historias de Usuario

| Prueba                            |1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|
|-----------------------------------|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|
| UTB-1:testGetAchievement          |-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|
| UTB-2:testGetById_Success         |-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|
| UTB-3:testSaveAchievement_Valid   |-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|
| UTB-4:testDeleteAchievementById   |-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|
| UTB-5:serviceCreated              |-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|
| UTB-6:testSwimValidMove           |-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|
| UTB-7:testJumpValidMove           |-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|
| UTB-8:testMoveSalmonToTile        |-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|  
| UTB-9:testSaveTile                |-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|-|

## 6. Criterios de Aceptación

- Todas las pruebas unitarias deben pasar con éxito antes de la entrega final del proyecto.
- La cobertura de código debe ser al menos del 70%.
- No debe haber fallos críticos en las pruebas de integración y en la funcionalidad.

## 7. Conclusión

Este plan de pruebas establece la estructura y los criterios para asegurar la calidad del software desarrollado. Es responsabilidad del equipo de desarrollo y pruebas seguir este plan para garantizar la entrega de un producto funcional y libre de errores.
