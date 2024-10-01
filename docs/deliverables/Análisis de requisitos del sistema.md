# Documento de análisis de requisitos del sistema

_Esta es una plantilla que sirve como guía para realizar este entregable. Por favor, mantén las mismas secciones y los contenidos que se indican para poder hacer su revisión más ágil._  

## Introducción

_En esta sección debes describir de manera general cual es la funcionalidad del proyecto a rasgos generales. ¿Qué valor puede aportar? ¿Qué objetivos pretendemos alcanzar con su implementación? ¿Cuántos jugadores pueden intervenir en una partida como máximo y como mínimo? ¿Cómo se desarrolla normalmente una partida?¿Cuánto suelen durar?¿Cuando termina la partida?¿Cuantos puntos gana cada jugador o cual es el criterio para elegir al vencedor?_

En este proyecto se implementará de forma online el juego Upstream, un juego por turnos de 2 - 5 jugadores. Con una duración aproximada de 20-30 minutos.

El juego se ubica en primavera donde el deshielo llena los cauces de los ríos, abriendo el camino de vuelta para salmones. Cada jugador controlará un banco de salmones que remontará el rio para dejar sus huevos en el lugar donde nacieron, durante el camino deberán evitar ser devorados por varios depredadores naturales como pueden ser osos, garzas o águilas.

Cuando todos los salmones estén en la zona de desove en lo alto del río, o hayan perecido, la partida acaba y el jugador con más puntos será el ganador. 
Para la preparación del juego se seguirán los siguientes pasos: 

1.	Colocar las losetas de mar, donde los salmones empezarán su viaje. 
2.	El resto de las losetas serán barajadas y colocadas formando una pila de robo para posteriormente crear el tablero de juego. 
3.	Cada jugador elige un color y se le asignará el banco de salmones con el color que cada jugador haya escogido, con la finalidad de que se identifiquen a los salmones de los jugadores. 
4.	Se colocará una ficha de salmón en cada loseta de mar (4 en total) por la cara donde aparecen dos salmones. Teniendo como resultado en cada loseta de mar tantas fichas de salmón como jugadores haya. 
5.	Una vez colocadas las fichas se formará el tablero, para ello el jugador que lleve menos tiempo sin mover salmón y en sentido de las agujas del reloj, cogerá una loseta de la pila de robo y la colocará en el tablero (al colocar las fichas se buscará completar la primera columna, no se puede colocar losetas en otras sin haber completado previamente la anterior), se repetirá este paso hasta que tengamos 4 losetas en cada fila que forman las 3 losetas de mar del comienzo.  
6.	Una vez creado el tablero, al siguiente jugador que le correspondería colocar ficha se le otorga la ficha de inicio, la cual cambia en cada ronda para saber quién empieza su turno primero.

Una vez creado el tablero se explicará la mecánica de juego:
Empezando por el jugador inicial, los jugadores toman turnos en sentido horario para mover sus fichas de Salmón. Disponen de 5 puntos de movimientos que deben gastar obligatoriamente. Una vez que todos los jugadores hayan realizado su turno, se habrá completado una ronda. Al final de cada ronda, el jugador inicial entrega la ficha de jugador inicial al siguiente jugador, retira las 3 últimas losetas de río y coloca 3 más de la pila en la parte superior del río, formando una nueva línea. Puede elegir la orientación de las losetas si es relevante (si tienen obstáculos). Si se retira una loseta donde hay una o más fichas de Salmón, se devuelven a la caja

¡IMPORTANTE!
Durante la primera ronda de juego, no se retiran losetas, sólo se colocan 3 nuevas losetas. Al final de la segunda ronda, se retiran las 4 losetas de mar, y se colocan 3 nuevas losetas. Tras esto, cada ronda se irá retirando y colocando losetas de 3 en 3 hasta agotar la pila de losetas.

Se podrá mover de dos formas distintas:
-	Nadar: Moverse de una loseta a otra sin obstáculos en medio se considera nadar. Nadar cuesta 1 punto por loseta a la que se desplace la ficha. Si una loseta está llena (capacidad = tantas fichas como jugadores), las fichas de salmón no pueden cruzarla nadando ni pararse en ella.
-	Saltar: Moverse de una loseta a otra ignorando todos los obstáculos se considera saltar. Cuesta 1 punto de movimiento, más 1 punto por cada loseta saltada. Sólo se puede saltar en línea recta, no se puede cambiar de dirección durante el salto

Cuando se vayan a colocar las últimas dos losetas de río, éstas deben colocarse a los lados, para poner las de desove en el centro, al final del río. Cuando una ficha llegue a la primera loseta de desove debe detenerse y ya no podrán gastarse puntos de movimiento con esa ficha. Al final de cada ronda se sigue eliminando la fila inferior del río, pero no se colocan nuevas losetas. En lugar de eso se mueven todas las fichas en el lago del desove a la casilla siguiente.

En cuanto a los criterios de puntuación:
Cuando todos los salmones estén en las losetas de desove o en la caja, se acaba la partida automáticamente y cada jugador recibe sus puntos: 
-	Por cada salmón (que no ficha de salmón) que tenga, 1 punto. 
-	Por cada ficha de salmón que tenga, 1 punto por cada huevo que haya en la casilla de desove donde se encuentra.
  
El jugador con mayor puntuación será el ganador. En caso de empate ganará el que tenga más salmones. Si persiste el empate ganará quien tenga más fichas o en su defecto, quien tenga sus fichas más adelantadas.

(https://drive.google.com/file/d/19Ku1wfw4lbaCAq-IUtilbu90doZeNdWA/view?usp=sharing)

## Tipos de Usuarios / Roles

Jugador: Usuario del juego con capacidad de crear partidas, crear y eliminar su cuenta, iniciar y cerrar sesión, editar su perfil, añadir, invitar y eliminar amigos. Además de jugar el propio juego. 

Administrador:  Usuario encargado de supervisar y controlar el funcionamiento de la aplicación, asegurando su eficiencia y seguridad. Este usuario tiene privilegios respecto a los jugadores, pudiendo hacer lo mismo que ellos sin tener que ser el propio jugador para modificar sus datos. 


## Historias de Usuario

A continuación se definen  todas las historias de usuario a implementar:
_Os recomentamos usar la siguiente plantilla de contenidos que usa un formato tabular:_
 ### HU-(ISSUE#ID): Nombre ([Enlace a la Issue asociada a la historia de usuario]()
|Descripción de la historia siguiendo el esquema:  "Como <rol> quiero que el sistema <funcionalidad>  para poder <objetivo/beneficio>."| 
|-----|
|Mockups (prototipos en formato imagen de baja fidelidad) de la interfaz de usuario del sistema|
|Decripción de las interacciones concretas a realizar con la interfaz de usuario del sistema para lleva a cabo la historia. |

### H1-(ISSUE#21): Crear una cuenta ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/21]) 
Como jugador quiero que el sistema me permita crear una nueva cuenta para poder guardar mi progreso y que me puedan identificar mediante un nombre.

### H2-(ISSUE#24): Eliminar una cuenta ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/24]) 
Como jugador o administrador quiero que el sistema me permita eliminar mi cuenta para poder borrar de la base de datos todos mis datos.  

### H3-(ISSUE#25): Editar una cuenta ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/25]) 
Como jugador o administrador quiero que el sistema me permita editar la cuenta para poder cambiar mi nombre o credenciales.  

### H4-(ISSUE#26): Inicio de sesión ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/26]) 
Como jugador o administrador quiero que el sistema me permita iniciar sesión con mis credenciales asociadas a una cuenta para poder jugar una partida. 

### H5-(ISSUE#27): Cerrar sesión ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/27]) 

Como jugador o administrador quiero que el sistema me permita cerrar mi sesión para poder iniciar sesión con otras cuentas.  

### H6-(ISSUE#28): Crear partida ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/28]) 

Como jugador quiero que el sistema me permita crear una partida para invitar a mis amigos.  

### H7-(ISSUE#29): Unirse a una partida ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/29]) 

Como jugador quiero que el sistema me permita unirme a una partida para poder unirme a partidas que no haya creado yo. 

### H8-(ISSUE#30): Invitar amigos a mi partida ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/30]) 

Como jugador quiero que el sistema me deje invitar a los amigos que desee a mi partida para poder jugar con ellos.  

###H8-(ISSUE#31): Abandonar partida ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/31]) 

Como jugador quiero que el sistema me permita abandonar la partida que estoy jugando para poder jugar otra, o en el caso de que pierda todos mis salmones no tener que esperar hasta que el resto de los jugadores acaben la partida. 

###H9-(ISSUE#32): Mover ficha ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/32]) 

Como jugador quiero que el sistema me permita mover una ficha durante una partida para seguir el transcurso del juego. Podemos mover ficha de dos formas distintas: 

Moverse de una loseta a otra sin obstáculos entre medio se considera nadar. Nadar cuesta 1 punto por loseta a la que se desplace la ficha. 

Moverse de una loseta a otra ignorando todos los obstáculos se considera saltar. Cuesta 1 punto de movimiento, más 1 punto por cada loseta saltada. Sólo se puede saltar en línea recta (no se puede cambiar de dirección durante el salto). 

###H10-(ISSUE#33): Lista de amigos ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/33]) 

Como jugador quiero que el sistema me permita tener una lista con los amigos que tengo para poder invitarlos e interaccionar con ellos (apartado de mensajería). 

###H11-(ISSUE#34): Añadir amigos ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/34]) 

Como jugador quiero que el sistema me permita añadir personas a mi lista de amigos para luego poder invitarlos en partidas o unirme a ellos. 

###H12-(ISSUE#35): Eliminar amigos ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/35]) 

Como jugador quiero que el sistema me permita eliminar a uno o varios amigos de mi lista de amigos para poder modificar mi lista de amigos. 

###H13-(ISSUE#): Listo para jugar ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/36]) 

Como jugador quiero que el sistema me permita cambiar mi estado a listo para jugar. Una vez todos los jugadores tengan este mismo estado comenzará la regla de negocio R1 (Iniciar partida). 
## Diagrama conceptual del sistema
![DIAGRAMA UML UPSTREAM](https://github.com/user-attachments/assets/0b32b23e-4569-4829-ae97-0beb2ba59e28)

       

## Reglas de Negocio
### R-< X > < Nombre Regla de negocio >
_< Descripción de la restricción a imponer >_

_Ej:_ 
### R1 – Diagnósticos imposibles
El diagnóstico debe estar asociado a una enfermedad que es compatible con el tipo de mascota de su visita relacionada. Por ejemplo, no podemos establecer como enfermedad diagnosticada una otitis cuando la visita está asociada a una mascota que es un pez, porque éstos no tienen orejas ni oídos (y por tanto no será uno de los tipos de mascota asociados a la enfermedad otitis en el vademecum).

…

_Muchas de las reglas del juego se transformarán en nuestro caso en reglas de negocio, por ejemplo, “la carta X solo podrá jugarse en la ronda Y si en la ronda anterior se jugó la carta Z”, o “en caso de que un jugador quede eliminado el turno cambia de sentido”_


