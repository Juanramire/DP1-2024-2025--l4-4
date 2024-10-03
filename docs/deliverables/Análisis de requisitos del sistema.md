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


*- Mockup de la interfaz de usuario H1*


![image](https://github.com/user-attachments/assets/2170da61-d563-4238-8593-f15d9917638e)



### H2-(ISSUE#24): Eliminar una cuenta ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/24]) 
Como jugador o administrador quiero que el sistema me permita eliminar mi cuenta para poder borrar is datos de la bsae de datos.  


*- Mockup de la interfaz de usuario H2*


![image](https://github.com/user-attachments/assets/414b4ef3-705a-440c-89bd-30a8dbb2af5b)



### H3-(ISSUE#25): Editar una cuenta ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/25]) 
Como jugador o administrador quiero que el sistema me permita editar la cuenta para poder cambiar mi nombre o credenciales.  


*- Mockup de la  interfaz de usuario H3*


![image](https://github.com/user-attachments/assets/069eb5d9-7bb6-47cc-a71b-6faa144db7cb)



### H4-(ISSUE#26): Inicio de sesión ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/26]) 
Como jugador o administrador quiero que el sistema me permita iniciar sesión con mis credenciales asociadas a una cuenta para poder jugar una partida. 


*- Mockup de la interfaz de usuario H4*


![image](https://github.com/user-attachments/assets/7004b767-ef9f-466f-aba2-1f4c65881d9b)



### H5-(ISSUE#27): Cerrar sesión ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/27]) 
Como jugador o administrador quiero que el sistema me permita cerrar mi sesión para poder iniciar sesión con otras cuentas.  

### H6-(ISSUE#28): Crear partida ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/28]) 
Como jugador quiero que el sistema me permita crear una partida para jugar.  

### H7-(ISSUE#29): Unirse a una partida ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/29]) 
Como jugador quiero que el sistema me permita unirme a una partida en la cual esté invitado. 


*- Mockup de las interfaces de usuario H6 y H7*


![image](https://github.com/user-attachments/assets/1b3a8f0b-3b1e-414e-ba8f-db0b3ffa4d68)



### H8-(ISSUE#30): Invitar amigos a mi partida ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/30])
Como jugador quiero que el sistema me deje invitar a los amigos que desee (un máximo de 5) a mi partida para poder jugar con ellos.  


*- Mockup de la interfaz de usuario H8*


![image](https://github.com/user-attachments/assets/72a0eb9f-5450-495c-8768-f472a9915089)



### H9-(ISSUE#31): Abandonar partida ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/31]) 
Como jugador quiero que el sistema me permita abandonar la partida que estoy jugando para poder jugar otra, o en el caso de que pierda todos mis salmones no tener que esperar hasta que el resto de los jugadores acaben la partida. 


*- Mockup de la interfaz de usuario H9*


![image](https://github.com/user-attachments/assets/a5226fc1-0962-4b25-8a40-e45ee282fbb4)



### H10-(ISSUE#32): Mover ficha ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/32]) 
Como jugador quiero que el sistema me permita mover una ficha durante una partida para seguir el transcurso del juego. Podemos mover ficha de dos formas distintas: 

- Moverse de una loseta a otra sin obstáculos entre medio se considera nadar. Nadar cuesta 1 punto por loseta a la que se desplace la ficha. 
- Moverse de una loseta a otra ignorando todos los obstáculos se considera saltar. Cuesta 1 punto de movimiento, más 1 punto por cada loseta saltada. Sólo se puede saltar en línea recta (no se puede cambiar de dirección durante el salto). 

### H11-(ISSUE#33): Lista de amigos ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/33]) 
Como jugador quiero que el sistema me permita tener una lista con los amigos que tengo para poder invitarlos e interaccionar con ellos (por ejemplo, un apartado de mensajería).


*- Mockup de la interfaz de usuario H11 y H13*


![image](https://github.com/user-attachments/assets/562dff28-269a-47c1-ab5b-b6510f976579)



### H12-(ISSUE#34): Añadir amigos ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/34]) 
Como jugador quiero que el sistema me permita añadir personas a mi lista de amigos para luego poder invitarlos en partidas o unirme a ellos. 

*- Mockup de la interfaz de usuario H12*


![image](https://github.com/user-attachments/assets/a60a1826-92f3-47f2-b6b2-02649f70a3f7)



### H13-(ISSUE#35): Eliminar amigos ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/35]) 
Como jugador quiero que el sistema me permita eliminar a uno o varios amigos de mi lista de amigos para poder modificar mi lista de amigos. 

### H14-(ISSUE#36): Listo para jugar ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/36]) 
Como jugador quiero que el sistema me permita cambiar mi estado a "listo para jugar". Una vez todos los jugadores tengan este mismo estado comenzará la regla de negocio R1 (Iniciar partida). 


*- Mockup de la interfaz de usuario H14*


![image](https://github.com/user-attachments/assets/07662276-e098-448e-862b-1300094cb93c)




### H14-(ISSUE#38): Consultar datos de los desarrolladores del proyecto ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/38])
Como jugador quiero que el sistema me permita ver los desarrolladores del proyecto.


### H15-(ISSUE#39): Gestión de logros ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/39])


*- Mockup de la interfaz de usuario H15*


![image](https://github.com/user-attachments/assets/ff496aa2-dcad-4e16-8313-1800e8be138f)



## Diagrama conceptual del sistema
![DIAGRAMA UML UPSTREAM](https://github.com/user-attachments/assets/0b32b23e-4569-4829-ae97-0beb2ba59e28)

       

## Reglas de Negocio
### R-< X > < Nombre Regla de negocio >
### R1- Inicio de partida

Cuando todos los jugadores estén preparados para jugar el sistema iniciará la partida. 

### R2- Fin de partida 

Cuando todos los salmones estén en la zona de desove la partida acabará automáticamente y cada jugador recibirá sus puntos. 

### R3- Puntuación 

Al acabar la partida el sistema calculará los puntos de manera que por cada salmón que tenga en la zona de desove obtendrá un punto, y por cada ficha de salmón que tenga 1 punto por cada huevo que haya en la casilla de desove en la que se encuentra. 

### R4- Edad mínima jugador 

Una persona menor de 8 años no podrá registrarse para jugar. 

### R5- Número de jugadores 

De 2-5 jugadores, en el caso que solo participen 2 jugadores se jugarán con reglas distintas. 

### R6- Reparto de ficha inicial 

Una vez montado el tablero de juego se le otorga la ficha inicial al jugador que le correspondería poner la siguiente loseta en el tablero. 

### R8- Colocar loseta en lugar incorrecto 

Las losetas siempre se deberán colocar completando primero la columna correspondiente (teniendo en cuenta que jugamos en horizontal). 

### R9- No gastar más puntos de movimientos de los disponibles 

En cada turno cada jugador tendrá 5 puntos de movimiento para repartir entre sus salmones, una vez agotados comenzará el turno del siguiente jugador. 

### R10- Losetas 

Dependiendo los tipos de losetas adyacentes, el jugador podrá mantener o perder salmones. Identificamos los siguientes tipos de losetas: 

  Agua: Es una loseta sin normas especiales. 

  Mar: Son las losetas de inicio de la partida, donde ponemos las fichas de salmón inicialmente. 

  Desove: Son las losetas finales del juego, estas losetas indicarán el ganador de la ronda.  

  Oso: Si una ficha de salmón salta hacia o desde aquí, pierdes un salmón. Estas losetas contienen también salto de agua. 

  Águila: Si una ficha de salmón nada en esta loseta, pierdes un salmón y se voltea la loseta. 

  Garza: Al final del turno, pierdes un salmón de una de las fichas que tenas en esta loseta. Si tienes 2 fichas de salmón en una loseta de garza solo perderás   un salmón de una de esas 2 fichas, en cambio, si tienes 2 fichas de salmón en losetas de garza diferentes perderás 2 salmones en vez de 1. 

  Roca: En esta loseta cabe una ficha de salmón menos que en el resto de losetas, estas losetas no se usan en partidas de 2 jugadores. 

  Salto de agua: Los salmones tienen que saltar estos obstáculos para superarlos. 

  Rápidos: Los salmones se mueven sin usar puntos de movimiento en la dirección que indica la flecha que aparece dibujada en la loseta. 

### R11- Fichas 

Vamos a encontrar distintos tipos de fichas con distintos de uso dentro del juego: 

  Fichas de Salmón: Por un lado muestran 2 salmones y por el otro un único salmón. Cada jugador contará con 4 fichas. 

  Fichas de Color: Cada jugador tendrá una ficha de color diferente correspondiente con el color de las fichas de salmón para que no se les olvide su color. 

  Fichas de Roca: Puedes poner las fichas de roca sobre las losetas de roca para recordar su efecto. 

  Fichas de Remolino: Sirven para tapar las rocas al jugar con la variante remolino, estas fichas nos permiten jugar con losetas de roca en partidas de 2 
  jugadores. 

  Fichas de Movimiento: Cada vez que un jugador gaste un punto de movimiento se entrega esta ficha al siguiente jugador. 

### R12- Movimiento de fichas en turnos ajenos 

Un jugador que no esté en su turno no puede mover ninguna de sus fichas de salmón, tendrá que esperar a tener la ficha de movimiento en posesión para moverla. 

### R13- Movimiento de fichas ajenas 

Un jugador no podrá mover las fichas de salmón de otros jugadores, solo podrá mover las fichas de salmón correspondientes al color de su ficha de color. 

_Ej:_ 
### R1 – Diagnósticos imposibles
El diagnóstico debe estar asociado a una enfermedad que es compatible con el tipo de mascota de su visita relacionada. Por ejemplo, no podemos establecer como enfermedad diagnosticada una otitis cuando la visita está asociada a una mascota que es un pez, porque éstos no tienen orejas ni oídos (y por tanto no será uno de los tipos de mascota asociados a la enfermedad otitis en el vademecum).

…

_Muchas de las reglas del juego se transformarán en nuestro caso en reglas de negocio, por ejemplo, “la carta X solo podrá jugarse en la ronda Y si en la ronda anterior se jugó la carta Z”, o “en caso de que un jugador quede eliminado el turno cambia de sentido”_


