# Documento de análisis de requisitos del sistema


## Introducción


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

Administrador:  Usuario encargado de supervisar y controlar el funcionamiento de la aplicación, asegurando su eficiencia y seguridad. Este usuario tiene privilegios respecto a los jugadores, pudiendo hacer lo mismo que ellos sin tener que ser el propio jugador para modificar sus datos y todo lo referido al funcionamento del juego y el sitio web. 


## Historias de Usuario

A continuación se definen  todas las historias de usuario a implementar:


### H1-(ISSUE#21): Crear una cuenta ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/21]) 
Como jugador quiero que el sistema me permita crear una nueva cuenta para poder guardar mi progreso y que me puedan identificar mediante un nombre.


*- Mockup de la interfaz de usuario H1*


![image](https://github.com/user-attachments/assets/2170da61-d563-4238-8593-f15d9917638e)



### H2-(ISSUE#24): Eliminar una cuenta ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/24]) 
Como jugador o administrador quiero que el sistema me permita eliminar mi cuenta para poder borrar mis datos de la base de datos.  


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


*- Mockup de la interfaz de usuario H5*


![image](https://github.com/user-attachments/assets/9252f1c7-4fc4-4fb1-9253-17e58a9ecbc3)



### H6-(ISSUE#28): Editar partida ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/97]) 
Como jugador quiero que el sistema me permita editar una partida que he creado. 


*- Mockup de la interfaz de usuario H6*


![image](https://github.com/user-attachments/assets/1f4e05b5-5d1f-474c-9990-efedbaabb619)



### H7-(ISSUE#28): Crear partida ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/28]) 
Como jugador quiero que el sistema me permita crear una partida para jugar.  

### H8-(ISSUE#29): Unirse a una partida ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/29]) 
Como jugador quiero que el sistema me permita unirme a una partida en la cual esté invitado o sepa el código de unión. 


*- Mockup de las interfaces de usuario H7 y H8*


![image](https://github.com/user-attachments/assets/1b3a8f0b-3b1e-414e-ba8f-db0b3ffa4d68)



### H9-(ISSUE#30): Invitar amigos a mi partida ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/30])
Como jugador quiero que el sistema me deje invitar a los amigos que desee (un máximo de 5) a mi partida para poder jugar con ellos.  


*- Mockup de la interfaz de usuario H9*


![image](https://github.com/user-attachments/assets/72a0eb9f-5450-495c-8768-f472a9915089)



### H10-(ISSUE#31): Abandonar partida ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/31]) 
Como jugador quiero que el sistema me permita abandonar la partida que estoy jugando para poder jugar otra, o en el caso de que pierda todos mis salmones, no tener que esperar hasta que el resto de los jugadores acaben la partida. 


*- Mockup de la interfaz de usuario H10*


![image](https://github.com/user-attachments/assets/a5226fc1-0962-4b25-8a40-e45ee282fbb4)



### H11-(ISSUE#32): Mover ficha ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/32]) 
Como jugador quiero que el sistema me permita mover una ficha durante una partida para seguir el transcurso del juego. Podemos mover ficha de dos formas distintas: 

- Moverse de una loseta a otra sin obstáculos entre medio se considera nadar. Nadar cuesta 1 punto por loseta a la que se desplace la ficha. 
- Moverse de una loseta a otra ignorando todos los obstáculos se considera saltar. Cuesta 1 punto de movimiento, más 1 punto por cada loseta saltada. Sólo se puede saltar en línea recta (no se puede cambiar de dirección durante el salto). 

### H12-(ISSUE#33): Lista de amigos ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/33]) 
Como jugador quiero que el sistema me permita tener una lista con los amigos que tengo para poder invitarlos e interaccionar con ellos (por ejemplo, un apartado de mensajería).


*- Mockup de la interfaz de usuario H12 y H14*


![image](https://github.com/user-attachments/assets/562dff28-269a-47c1-ab5b-b6510f976579)



### H13-(ISSUE#34): Añadir amigos ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/34]) 
Como jugador quiero que el sistema me permita añadir personas a mi lista de amigos para luego poder invitarlos en partidas o unirme a ellos. 


*- Mockup de la interfaz de usuario H13*


![image](https://github.com/user-attachments/assets/a1012a05-f63b-4b94-9437-fcd2efa87f85)



### H14-(ISSUE#35): Eliminar amigos ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/35]) 
Como jugador quiero que el sistema me permita eliminar a uno o varios amigos de mi lista de amigos para poder modificar mi lista de amigos. 


### H15-(ISSUE#36): Listo para jugar ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/36]) 
Como jugador quiero que el sistema me permita cambiar mi estado a "listo para jugar". Una vez todos los jugadores tengan este mismo estado comenzará la regla de negocio R1 (Iniciar partida). 


*- Mockup de la interfaz de usuario H15*


![image](https://github.com/user-attachments/assets/07662276-e098-448e-862b-1300094cb93c)



### H16-(ISSUE#38): Consultar datos de los desarrolladores del proyecto ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/38])
Como jugador quiero que el sistema me permita ver los desarrolladores del proyecto.


*- Mockup de la interfaz de usuario H16*


![image](https://github.com/user-attachments/assets/052a675d-a32e-46a0-9b2b-75d6b5d3148c)



### H17-(ISSUE#39): Gestión de logros ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/39])
Como jugador quiero poder ver los logros disponibles. Y como administrador (desarrollador) quiero poder verlos, crearlos, editarlos o eliminarlos.

Para administradores:

*- Mockup de la interfaz de usuario H16.1*

![image](https://github.com/user-attachments/assets/2a6e3d36-8bf7-4905-b31a-82615a2ac93a)

Para jugadores:

*- Mockup de la interfaz de usuario H16.2*

![image](https://github.com/user-attachments/assets/2448d61e-e97c-4d81-beae-37b83e221e78)


### H18-(ISSUE#46): Crear/Modificar logros ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/46])
Como administrador quiero que el sistema me permita crear/modificar logros con la finalidad de cambiar el nombre, método de obtención o añadir nuevos.

*- Mockup de la interfaz de usuario H18*

![image](https://github.com/user-attachments/assets/733b3119-db88-47f0-9cbd-cbbe51a32c6c)

### H19-(ISSUE#100): Ver número de jugadores actuales ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/100])
Como jugador quiero ver el número de jugadores actuales en la player list esperando a comenzar la partida.

*- Mockup de la interfaz de usuario H19*

![image](https://github.com/user-attachments/assets/5cb09198-55e3-4f42-a7b8-3f1db8947f88)


### H20-(ISSUE#101): Ver la lista de jugadores que participarán en la partida ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/101])
Como jugador quiero ver el nombre de los jugadores con los que jugaré la partida, una vez metidos en la player list.


### H21-(ISSUE#102): Visualización del botón play([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/102])
Como creador de la partida quiero que me aparezca un botón de play para iniciar la partida cuando quiera.


*- Mockup de la interfaz de usuario H20, H21*

![image](https://github.com/user-attachments/assets/f1e0c1ab-b314-4e44-a17a-baaf7ab3db63)



### H22-(ISSUE#103): Visualización de player en el tablero ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/103])
Como jugador quiero ver un icono de cada participante de la partida para poder identificarlos.

### H23-(ISSUE#104): Visualización de las fichas en el tablero ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/104])
Como jugador quiero ver mis fichas en el tablero para poder planear una estrategia dependiendo del desarrollo de la partida.

### H24-(ISSUE#105): Establecimiento de color de jugador ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/105])
Como jugador quiero ver el color que se me otorga en cada partida para distinguir mis fichas de los demás.


*- Mockup de la interfaz de usuario H22, H23, H24*

![image](https://github.com/user-attachments/assets/62181db8-4179-4913-81e2-50732195fd97)



### H25-(ISSUE#106): Establecimiento de turno de jugador ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/106])
Como jugador quiero ver cuando me toca mover ficha para que la partida lleve un orden lógico de turnos.


*- Mockup de la interfaz de usuario H25*

![image](https://github.com/user-attachments/assets/f280a7db-3e4a-4305-b356-4059c568da95)


### H26-(ISSUE#108): Colocar loseta ([https://github.com/gii-is-DP1/DP1-2024-2025--l4-4/issues/108])
Como jugador quiero colocar una loseta cada vez que sea mi turno a la hora de montar el tablero para empezar a jugar.


## Diagrama conceptual del sistema

![image](https://github.com/user-attachments/assets/15b333b4-7d7e-4dcf-bb58-8caae954efbd)

## Reglas de Negocio


### R1- Inicio de partida

Cuando todos los jugadores estén preparados para jugar el sistema iniciará la partida. 

### R2- Fin de partida 

Cuando todos los salmones estén en la zona de desove la partida acabará automáticamente y cada jugador recibirá sus puntos. 

### R3- Puntuación 

Al acabar la partida el sistema calculará los puntos de manera que por cada salmón que tenga en la zona de desove obtendrá un punto, y por cada ficha de salmón que tenga 1 punto por cada huevo que haya en la casilla de desove en la que se encuentra. 

### R4- Edad mínima jugador 

Una persona menor de 8 años no podrá registrarse para jugar. 

### R5- Número de jugadores 

De 2-5 jugadores, en el caso que solo participen 2 jugadores se jugarán con reglas distintas (uso de la variante remolino en las losetas de roca). Además de que no podré participar en una partida donde ya estén jugando 5 jugadores.

### R6- Reparto de ficha inicial 

Una vez montado el tablero de juego se le otorga la ficha inicial al jugador que le correspondería poner la siguiente loseta en el tablero. 

### R8- Colocar loseta en lugar incorrecto 

Las losetas siempre se deberán colocar completando primero la columna correspondiente (teniendo en cuenta que jugamos en horizontal). 

### R9- No gastar más puntos de movimientos de los disponibles 

En cada turno cada jugador tendrá 5 puntos de movimiento para repartir entre sus salmones, una vez agotados comenzará el turno del siguiente jugador. 

### R10- Losetas 

Dependiendo los tipos de losetas adyacentes, el jugador podrá mantener o perder salmones. Identificamos los siguientes tipos de losetas: 

  - Agua: Es una loseta sin normas especiales. 

  - Mar: Son las losetas de inicio de la partida, donde ponemos las fichas de salmón inicialmente. 

  - Desove: Son las losetas finales del juego, estas losetas indicarán el ganador de la ronda.  

  - Oso: Si una ficha de salmón salta hacia o desde aquí, pierdes un salmón. Estas losetas contienen también salto de agua.
    
  - Águila: Si una ficha de salmón nada en esta loseta, pierdes un salmón y se voltea la loseta. 

  - Garza: Al final del turno, pierdes un salmón de una de las fichas que tenas en esta loseta. Si tienes 2 fichas de salmón en una loseta de garza solo perderás   un salmón de una de esas 2 fichas, en cambio, si tienes 2 fichas de salmón en losetas de garza diferentes perderás 2 salmones en vez de 1. 

  - Roca: En esta loseta cabe una ficha de salmón menos que en el resto de losetas, estas losetas no se usan en partidas de 2 jugadores. 

  - Salto de agua: Los salmones tienen que saltar estos obstáculos para superarlos. 

  - Rápidos: Los salmones se mueven sin usar puntos de movimiento en la dirección que indica la flecha que aparece dibujada en la loseta (esta loseta pertenece a una expansión con el fin de aumentar el nivel de dificultad de la partida).
    
### R11- Fichas 

Vamos a encontrar distintos tipos de fichas con distintos de uso dentro del juego: 

  - Fichas de Salmón: Por un lado muestran 2 salmones y por el otro un único salmón. Cada jugador contará con 4 fichas. 

  - Fichas de Color: Cada jugador tendrá una ficha de color diferente correspondiente con el color de las fichas de salmón para que no se les olvide su color. 

  - Fichas de Roca: Puedes poner las fichas de roca sobre las losetas de roca para recordar su efecto. 

  - Fichas de Remolino: Sirven para tapar las rocas al jugar con la variante remolino, estas fichas nos permiten jugar con losetas de roca en partidas de 2 
  jugadores. 

  - Fichas de Movimiento: Cada vez que un jugador gaste un punto de movimiento se entrega esta ficha al siguiente jugador. 

### R12- Movimiento de fichas de salmón en turnos ajenos 

Un jugador que no esté en su turno no puede mover ninguna de sus fichas de salmón, tendrá que esperar a tener la ficha de movimiento en posesión para moverla. 

### R13- Movimiento de fichas de salmón ajenas 

Un jugador no podrá mover las fichas de salmón de otros jugadores, solo podrá mover las fichas de salmón correspondientes al color de su ficha de color. 


## Decisiones de diseño de la interfaz
_En esta sección describiremos las decisiones de diseño que se han tomado a lo largo del desarrollo de la aplicación que vayan más allá de la mera aplicación de patrones de diseño o arquitectónicos._

### Decisión 1: Implementación de la visibilidad de la contraseña mediante el icono de ojo
#### Descripción del problema:

Uno de los requerimientos de usabilidad identificados durante el desarrollo de la aplicación era facilitar al usuario la posibilidad de ver su contraseña mientras la ingresa al crear o editar una partida. Esto permitiría reducir los errores al introducir la contraseña y mejorar la experiencia del usuario.

#### Alternativas de solución evaluadas:
#### Alternativa 1.a: No mostrar ninguna opción de visibilidad de contraseña, dejando la entrada oculta por defecto.

Ventajas: Se mantiene la entrada de la contraseña completamente privada y evita posibles exposiciones de la misma en situaciones públicas.
Inconvenientes: Podría generar frustración en los usuarios debido a errores al escribir la contraseña sin poder visualizarla.

#### Alternativa 1.b: Implementar un icono de “ojo” para permitir al usuario alternar entre ver y ocultar la contraseña.

Ventajas: Mejora la experiencia del usuario al permitirle verificar visualmente la contraseña si lo desea. Esto ayuda a reducir errores de tecleo y posibles fricciones en el proceso de inicio de sesión.
Inconvenientes: Existe un pequeño riesgo de que otros puedan ver la contraseña si el usuario elige mostrarla en un entorno inseguro.

#### Alternativa 1.c: Activar la visibilidad de la contraseña de manera automática durante un periodo breve después de que el usuario la escribe, desactivándose automáticamente luego de unos segundos.

Ventajas: Proporciona un equilibrio entre facilidad de uso y seguridad, al mostrar la contraseña solo brevemente.
Inconvenientes: Puede confundir a los usuarios si no comprenden cuándo o por qué la contraseña se oculta automáticamente. Además, requiere implementar una lógica de temporización adicional, lo que añade complejidad.

#### Justificación de la solución adoptada

Finalmente, se optó por la alternativa 1.b (icono de “ojo” que permite alternar la visibilidad de la contraseña) debido l control total por parte del usuario sobre cuándo mostrar u ocultar su contraseña. Esta solución fue la preferida dado que reduce la frustración del usuario sin introducir complejidad innecesaria y proporciona una experiencia intuitiva y fácilmente adaptable. Además, este enfoque minimiza el riesgo de exposición de la contraseña al no mostrarla automáticamente, sino solo bajo solicitud explícita del usuario, maximizando así tanto la seguridad como la facilidad de uso.

### Decisión 2: Restricción de edición de partidas solo para el creador
#### Descripción del problema:

Durante el desarrollo de creación de partidas en la aplicación, se planteó la necesidad de controlar quién puede editar los detalles de una partida una vez creada. En el diseño original, cualquier jugador participante en la partida podía visualizar la opción de edición. Sin embargo, esto generaba aumentaba el riesgo de conflictos si varios usuarios intentaban editar la partida simultáneamente. Era fundamental que el creador de la partida fuera el único con permiso para modificarla, asegurando así que los detalles de la partida permanecieran controlados por un único usuario.

#### Alternativas de solución evaluadas:
#### Alternativa 2.a: Permitir que todos los participantes puedan editar la partida.

Ventajas: Da flexibilidad a los usuarios, especialmente en partidas de equipo, permitiendo a cualquiera hacer ajustes rápidamente.
Inconvenientes: Puede dar lugar a inconsistencias si varios jugadores realizan ediciones sin coordinación. También existe el riesgo de que un usuario no autorizado modifique detalles críticos de la partida.

#### Alternativa 2.b: Solo el creador de la partida tiene acceso a la opción de edición, y los demás jugadores no pueden ver esta funcionalidad en su interfaz.

Ventajas: Garantiza que los cambios sean realizados solo por la persona responsable de la partida, manteniendo la consistencia de los datos. Además, oculta la opción de edición para los demás usuarios, evitando confusiones y reduciendo la interfaz a las opciones necesarias para cada rol.
Inconvenientes: Limita la capacidad de otros jugadores de realizar ajustes si el creador no está disponible, lo que podría afectar en partidas a largo plazo.

#### Alternativa 2.c: Permitir la edición solo al creador, pero agregar una función de "solicitud de edición" para que los demás participantes puedan proponer cambios, que el creador podrá aprobar o rechazar.

Ventajas: Proporciona una opción intermedia en la que solo el creador edita, pero los demás jugadores pueden sugerir modificaciones, lo que mejora la colaboración en la partida.
Inconvenientes: Agrega complejidad al diseño de la aplicación y podría resultar confuso para los usuarios. Además, requeriría notificaciones y manejo adicional de solicitudes, aumentando la carga de trabajo para el creador.

#### Justificación de la solución adoptada: 
Se seleccionó la alternativa 2.b en la cual solo el creador de la partida puede editarla y los demás usuarios no visualizan la opción de edición. Esta solución fue elegida por su simplicidad y su enfoque en la claridad y la consistencia de los datos, al evitar la posibilidad de cambios accidentales por parte de otros jugadores. Además, elimina confusiones en la interfaz al no mostrar funciones innecesarias para los usuarios que no tienen permisos de edición. Esta decisión asegura que la experiencia del usuario sea intuitiva y que la gestión de la partida permanezca bajo el control de quien la creó, manteniendo la organización del sistema y la estabilidad de los datos de las partidas.

### Decisión 3: Configuración de privacidad de partidas mediante contraseña
#### Descripción del problema:

Para gestionar el acceso a las partidas en la aplicación, surgió la necesidad de establecer un mecanismo que permitiera distinguir entre partidas públicas y privadas. Esto daría a los usuarios control sobre quién puede unirse a sus partidas. La opción más sencilla y accesible para los usuarios era la de configurar una partida como privada al añadir una contraseña durante el proceso de creación. Sin embargo, esto requería definir un flujo claro: en caso de que el usuario dejara el campo de contraseña vacío, la partida se crearía como pública y estaría abierta a cualquier jugador.

#### Alternativas de solución evaluadas:
#### Alternativa 3.a: Hacer que todas las partidas sean privadas y siempre requieran una contraseña.

Ventajas: Mayor control sobre quién puede unirse a las partidas, lo que aumenta la privacidad para todos los usuarios y elimina la posibilidad de que alguien acceda sin permiso.
Inconvenientes: Obliga a los usuarios a establecer una contraseña cada vez, lo cual puede ser inconveniente y añadir pasos innecesarios en el caso de partidas que quieren ser públicas.

#### Alternativa 3.b: Implementar una opción de "Privacidad" en el formulario de creación de partida, donde el usuario elige explícitamente entre "pública" o "privada", y solo en el caso de ser privada se solicita una contraseña.

Ventajas: Da claridad al usuario al permitirle decidir directamente si la partida es pública o privada, y solo requiere una contraseña en el segundo caso.
Inconvenientes: Añade un paso adicional en el formulario y se puede alargar el proceso de creación para los usuarios que solo quieren jugar rápidamente.

#### Alternativa 3.c: Crear partidas públicas por defecto si no se introduce una contraseña en el campo correspondiente. Si el usuario introduce una contraseña, la partida se configura automáticamente como privada.

Ventajas: Simplifica el flujo de creación de partidas al no requerir pasos adicionales. Al mismo tiempo, permite al usuario controlar la privacidad de la partida con solo añadir o no una contraseña, haciendo que el proceso sea más rápido e intuitivo.
Inconvenientes: Podría generar confusión en usuarios que no estén seguros de si una partida es pública o privada hasta después de crearla, aunque este riesgo se minimiza con mensajes claros en la interfaz.

#### Justificación de la solución adoptada: 
Se seleccionó la alternativa 3.c en la que la partida se configura como pública si el usuario no introduce una contraseña y como privada si la incluye. Esta solución fue preferida por su simplicidad y efectividad, permitiendo a los usuarios elegir el nivel de privacidad de una partida de manera rápida y natural. La decisión también evita añadir pasos adicionales en el proceso de creación, haciendo que la aplicación sea más accesible y rápida de usar. Además, esta configuración intuitiva disminuye la probabilidad de errores, pues el usuario decide la privacidad simplemente dejando el campo vacío o llenándolo con una contraseña.


### Decisión 4: Pantallas de Acceso Diferenciadas para Partidas Públicas y Privadas
#### Descripción del problema:

Para mejorar la experiencia de usuario al unirse a partidas, era necesario implementar un flujo diferenciado de acceso según el tipo de partida. Si una partida es pública, cualquier usuario debería poder unirse fácilmente desde una pantalla con un botón de "Join". En el caso de una partida privada, también debería mostrarse el botón de "Join", pero con un campo adicional para ingresar la contraseña.

#### Alternativas de solución evaluadas:

#### Alternativa 4.a: Crear pantallas diferenciadas para partidas públicas y privadas; la primera solo con un botón de "Join" y la segunda con el botón y un campo para ingresar la contraseña.

Ventajas: Mejora la experiencia de usuario al hacer el flujo de acceso claro y adaptado a cada tipo de partida, reduciendo errores y confusión.
Inconvenientes: Requiere el desarrollo de dos pantallas, lo que implica un esfuerzo adicional de diseño y programación.

#### Alternativa 4.b: Crear una pantalla genérica de acceso a partidas, donde el usuario ingrese una contraseña opcionalmente (sin diferenciar entre pública o privada).

Ventajas: Simplifica el desarrollo al usar una sola pantalla de acceso para todas las partidas.
Inconvenientes: Podría generar confusión en el usuario al no dejar claro cuándo la contraseña es necesaria y cuándo no. 

#### Justificación de la solución adoptada: 
Se seleccionó la alternativa 4.a, creando pantallas diferenciadas para partidas públicas y privadas. Esta opción ofrece una experiencia de usuario más intuitiva al presentar un flujo específico para cada tipo de partida. Los usuarios de partidas públicas pueden unirse con un solo clic, mientras que los de partidas privadas deben ingresar la contraseña, lo que refuerza la seguridad y claridad del acceso.


### Decisión 5: Control Exclusivo del Comienzo de la Partida por el Creador
#### Descripción del problema:

Para evitar problemas de sincronización y control en el inicio de la partida, era necesario establecer un mecanismo en el que solo el creador tuviera el permiso de comenzar la partida. Esto asegura que los jugadores tengan tiempo suficiente para unirse y prepararse antes de que la partida comience, y evita que cualquier otro jugador inicie el juego accidentalmente o sin coordinación.

#### Alternativas de solución evaluadas:

#### Alternativa 5.a: Permitir que cualquier jugador pueda iniciar la partida cuando esté listo.

Ventajas: Proporciona flexibilidad a los jugadores y permite que cualquier participante pueda comenzar si el creador no está disponible.
Inconvenientes: Puede generar caos y problemas de coordinación, ya que la partida podría comenzar sin que todos los jugadores estén preparados.

#### Alternativa 5.b: Restringir el botón de "Play" exclusivamente al creador de la partida, de modo que solo él tenga la capacidad de comenzar el juego.

Ventajas: Mejora la organización y la experiencia de juego al asegurar que todos los jugadores estén preparados y coordinados antes de iniciar.
Inconvenientes: Depende exclusivamente de la disponibilidad del creador para iniciar la partida, lo que podría ocasionar retrasos si el creador no está listo. 

#### Justificación de la solución adoptada: 
Se optó por la alternativa 5.b, permitiendo que solo el creador tenga acceso al botón de "Play" para iniciar la partida. Esta decisión garantiza un mejor control y coordinación, ya que el creador tiene la autoridad para iniciar el juego cuando todos los jugadores estén listos. Además, mejora la experiencia general al evitar inicios no planificados.






