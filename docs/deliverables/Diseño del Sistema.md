# Documento de diseño del sistema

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

## Diagrama(s) UML:

### Diagrama de Dominio/Diseño

![image](https://github.com/user-attachments/assets/7187e189-f252-4efe-896d-6774f552914e)


### Diagrama de Capas (incluyendo Controladores, Servicios y Repositorios)


![VLN1ZjiW5Bpp5IYdvB8_q2fAqjDAQHjjsWz0zgk3YY42lAgrwh_Ns2YCWKRAWSmy3_C6_7nmNbW_z8hTHVDRTCGt5qkEj1TU6itFOYIxuH-CDKeunqz6sFQBqTuQfSX6zAlmpIsXFC8N5PukyQjGlT4b_aCgAj6VhgPnR6wItgadxGixrs3UUTaWWpkKuDLFxGF3EMD_MGhbD3YfQ](https://github.com/user-attachments/assets/8712ae61-566d-465b-817e-9bb1a2da0eb7)




## Descomposición del mockups del tablero de juego en componentes

En esta sección procesaremos el mockup del tablero de juego (o los mockups si el tablero cambia en las distintas fases del juego). Etiquetaremos las zonas de cada una de las pantallas para identificar componentes a implementar. Para cada mockup se especificará el árbol de jerarquía de componentes, así como, para cada componente el estado que necesita mantener, las llamadas a la API que debe realizar y los parámetros de configuración global que consideramos que necesita usar cada componente concreto. 
Por ejemplo, para la pantalla de visualización de métricas del usuario en un hipotético módulo de juego social:

![Descomposición en componentes de la interfaz de estadísticas](https://github.com/gii-is-DP1/react-petclinic/assets/756431/12b36c37-39ed-422e-b8d9-56c94753cbdc)

  - App – Componente principal de la aplicación
    - $\color{orange}{\textsf{NavBar – Barra de navegación lateral}}$
      - $\color{darkred}{\textsf{[ NavButton ]. Muestra un botón de navegación con un icono asociado.}}$
    - $\color{darkblue}{\textsf{UserNotificationArea – Área de notificaciones e identificación del usuario actual}}$
    - $\color{blue}{\textsf{MetricsBar – En este componente se muestran las métricas principales del juego. Se mostrarán 4 métricas: partidas jugadas, puntos logrados, tiempo total, y cartas jugadas.}}$
      - $\color{darkgreen}{\textsf{[ MetricWell ] – Proporciona el valor y el incremento semanal de una métrica concreta. }}$
    - $\color{purple}{\textsf{GamesEvolutionChart – Muestra la tendencia de evolución en ellos últimos 4 meses en cuanto a partida jugadas, ganadas, perdidas y abandonadas.}}$
    - $\color{yellow}{\textsf{PopularCardsChart – Muestra la proporción de las N (parámetro de configuración) cartas más jugadas en el juego por el jugador.}}$
    - $\color{red}{\textsf{FrequentCoPlayersTable – Muestra los jugadores  con los que más se  ha jugado (de M en M donde M es un parámetro definido por la configuración del componente). Concretamente, se mostrarán la el nombre, la fecha de la última partida, la localización del jugador el porcentaje de partidas jugadas por ambos en las que el usuario ha ganado y si el jugador es amigo o no del usuario.}}$

## Documentación de las APIs
Se considerará parte del documento de diseño del sistema la documentación generada para las APIs, que debe incluir como mínimo, una descripción general de las distintas APIs/tags  proporcionadas. Una descripción de los distintos endpoints y operaciones soportadas. Y la especificación de las políticas de seguridad especificadas para cada endpoint y operación. Por ejemplo: “la operación POST sobre el endpoint /api/v1/game, debe realizarse por parte de un usuario autenticado como Player”.

Si lo desea puede aplicar la aproximación descrita en https://vmaks.github.io/2020/02/09/how-to-export-swagger-specification-as-html-or-word-document/ para generar una versión en formato Word de la especificación de la API generada por OpenAPI, colgarla en el propio repositorio y enlazarla en esta sección del documento.  En caso contrario debe asegurarse de que la interfaz de la documentación open-api de su aplicación está accesible, funciona correctamente, y está especificada conforme a las directrices descritas arriba.

## Patrones de diseño y arquitectónicos aplicados
En esta sección de especificar el conjunto de patrones de diseño y arquitectónicos aplicados durante el proyecto. Para especificar la aplicación de cada patrón puede usar la siguiente plantilla:

### Patrón: < Nombre del patrón >
*Tipo*: Arquitectónico | de Diseño

*Contexto de Aplicación*

Describir las partes de la aplicación donde se ha aplicado el patrón. Si se considera oportuno especificar el paquete donde se han incluido los elementos asociados a la aplicación del patrón.

*Clases o paquetes creados*

Indicar las clases o paquetes creados como resultado de la aplicación del patrón.

*Ventajas alcanzadas al aplicar el patrón*

Describir porqué era interesante aplicar el patrón.

## Decisiones de diseño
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



## Refactorizaciones

### Refactorización 1: 
En esta refactorización añadimos un mapa de parámetros a la partida para ayudar a personalizar la información precalculada de la que partimos en cada fase del juego.
#### Estado inicial del código
``` 
import { Table, Button } from "reactstrap";
import tokenService from "../services/token.service";
import useFetchState from "../util/useFetchState";
import { Link } from "react-router-dom";
import deleteFromList from "./../util/deleteFromList";
import { useState } from "react";
import getErrorModal from "./../util/getErrorModal";
const imgnotfound = "https://cdn-icons-png.flaticon.com/512/5778/5778223.png";
const jwt = tokenService.getLocalAccessToken();
/*const achievements = [
  {
    id: 1,
    name: "Experiencia básica",
    description: "Si juegas 10 partidas o más",
    badgeImage: "https://cdn-icons-png.flaticon.com/512/5243/5243423.png",
    threshold: "10",
    metric: "GAMES_PLAYED"
  },
  {
    id: 2,
    name: "Explorador",
    description: "Si juegas 25 partidas o más",
    badgeImage: "https://cdn-icons-png.flaticon.com/512/603/603855.png",
    threshold: "25",
    metric: "GAMES_PLAYED"
  },
  {
    id: 3,
    name: "Experto",
    description: "Si ganas 20 partidas o más",
    badgeImage: "https://cdn-icons-png.flaticon.com/512/4737/4737471.png",
    threshold: "20",
    metric: "VICTORIES"
  }
];*/
export default function AchievementList() {
  const [message, setMessage] = useState(null);
  const [visible, setVisible] = useState(false);
  const [alerts, setAlerts] = useState([]);
  const [achievements, setAchievements] = useFetchState([], `/api/v1/achievements`, jwt);
  const achievementList = achievements.map((a) => {
    return (
      <tr key={a.id}>
        <td className="text-center">{a.name}</td>
        <td className="text-center">{a.description}</td>
        <td className="text-center">
          <img
            src={a.badgeImage ? a.badgeImage : imgnotfound}
            alt={a.name}
            width="50px"
          />
        </td>
        <td className="text-center">{a.threshold}</td>
        <td className="text-center">{a.metric}</td>
        <td className="text-center">
          <Button outline color="warning" >
            <Link
              to={`/achievements/`+a.id} className="btn sm"
              style={{ textDecoration: "none" }}>Edit</Link>
          </Button>  
          <Button outline color="danger"
            onClick={() => deleteFromList(`/api/v1/achievements/${a.id}`, a.id, [achievements, setAchievements], [alerts, setAlerts], setMessage, setVisible)}>
              Delete
          </Button>
        </td>
      </tr>
    );
  });
  const modal = getErrorModal(setVisible, visible, message);
  return (
    <div>
      <div className="admin-page-container">
        <h1 className="text-center">Achievements</h1>
        <div>
          <Table aria-label="achievements" className="mt-4">
            <thead>
              <tr>
                <th className="text-center">Name</th>
                <th className="text-center">Description</th>
                <th className="text-center">Image</th>
                <th className="text-center">Threshold</th>
                <th className="text-center">Metric</th>
                <th className="text-center">Actions</th>
              </tr>
            </thead>
            <tbody>{achievementList}</tbody>
          </Table>
          <Button outline color="success" >
            <Link
              to={`/achievements/new`} className="btn sm"
              style={{ textDecoration: "none" }}>Create achievement</Link>
          </Button>
        </div>
      </div>
    </div>
  );
}
```

```
import { Table } from "reactstrap";
import tokenService from "../services/token.service";
import useFetchState from "../util/useFetchState";
import { useState } from "react";
import getErrorModal from "./../util/getErrorModal";
const imgnotfound = "https://cdn-icons-png.flaticon.com/512/5778/5778223.png";
const jwt = tokenService.getLocalAccessToken();
const achievements = [
    {
      id: 1,
      name: "Experiencia básica",
      description: "Si juegas 10 partidas o más",
      badgeImage: "https://cdn-icons-png.flaticon.com/512/5243/5243423.png",
      threshold: "10",
      metric: "GAMES_PLAYED"
    },
    {
      id: 2,
      name: "Explorador",
      description: "Si juegas 25 partidas o más",
      badgeImage: "https://cdn-icons-png.flaticon.com/512/603/603855.png",
      threshold: "25",
      metric: "GAMES_PLAYED"
    },
    {
      id: 3,
      name: "Experto",
      description: "Si ganas 20 partidas o más",
      badgeImage: "https://cdn-icons-png.flaticon.com/512/4737/4737471.png",
      threshold: "20",
      metric: "VICTORIES"
    }
  ];
export default function AchievementListPlayer() {
  const [message, setMessage] = useState(null);
  const [visible, setVisible] = useState(false);
  const [achievements, setAchievements] = useFetchState([], `/api/v1/achievements`, jwt);
  const achievementList = achievements.map((a) => {
    return (
      <tr key={a.id}>
        <td className="text-center">{a.name}</td>
        <td className="text-center">{a.description}</td>
        <td className="text-center">
          <img
            src={a.badgeImage ? a.badgeImage : imgnotfound}
            alt={a.name}
            width="50px"
          />
        </td>
        <td className="text-center">{a.threshold}</td>
        <td className="text-center">{a.metric}</td>
      </tr>
    );
  });
  const modal = getErrorModal(setVisible, visible, message);
  return (
    <div>
      <div className="admin-page-container">
        <h1 className="text-center">Achievements</h1>
        <div>
          <Table aria-label="achievements" className="mt-4">
            <thead>
              <tr>
                <th className="text-center">Name</th>
                <th className="text-center">Description</th>
                <th className="text-center">Image</th>
                <th className="text-center">Threshold</th>
                <th className="text-center">Metric</th>
              </tr>
            </thead>
            <tbody>{achievementList}</tbody>
          </Table>
        </div>
      </div>
    </div>
  );
}
```

#### Estado del código refactorizado

```
import { Table, Button } from "reactstrap";
import tokenService from "../services/token.service";
import useFetchState from "../util/useFetchState";
import { Link } from "react-router-dom";
import deleteFromList from "./../util/deleteFromList";
import { useState } from "react";
import getErrorModal from "./../util/getErrorModal";
import jwt_decode from "jwt-decode";

const imgnotfound = "https://cdn-icons-png.flaticon.com/512/5778/5778223.png";
const jwt = tokenService.getLocalAccessToken();
let role = []
if (jwt) {
  role = getRolesFromJWT(jwt); /*Cuidado que .authorities devuelve un array*/
}

function getRolesFromJWT(jwt) {
  return jwt_decode(jwt).authorities;
}


/*const achievements = [
  {
    id: 1,
    name: "Experiencia básica",
    description: "Si juegas 10 partidas o más",
    badgeImage: "https://cdn-icons-png.flaticon.com/512/5243/5243423.png",
    threshold: "10",
    metric: "GAMES_PLAYED"
  },
  {
    id: 2,
    name: "Explorador",
    description: "Si juegas 25 partidas o más",
    badgeImage: "https://cdn-icons-png.flaticon.com/512/603/603855.png",
    threshold: "25",
    metric: "GAMES_PLAYED"
  },
  {
    id: 3,
    name: "Experto",
    description: "Si ganas 20 partidas o más",
    badgeImage: "https://cdn-icons-png.flaticon.com/512/4737/4737471.png",
    threshold: "20",
    metric: "VICTORIES"
  }
];*/

export default function AchievementList() {
  const [message, setMessage] = useState('');
  const [visible, setVisible] = useState(false);
  const [alerts, setAlerts] = useState([]);
  const [achievements, setAchievements] = useFetchState([], `/api/v1/achievements`, jwt);

  const achievementList = achievements.map((a) => {
    return (
      <tr key={a.id}>
        <td className="text-center">{a.name}</td>
        <td className="text-center">{a.description}</td>
        <td className="text-center">
          <img
            src={a.badgeImage ? a.badgeImage : imgnotfound}
            alt={a.name}
            width="50px"
          />
        </td>
        <td className="text-center">{a.threshold}</td>
        <td className="text-center">{a.metric}</td>
        <td className="text-center">

          {/*Mostrar los botones de editar y eliminar solo si el usuario es ADMIN*/}
          {role[0] === "ADMIN" && (
            <>
              <Button outline color="warning" >
                <Link
                  to={`/achievements/`+a.id} className="btn sm"
                  style={{ textDecoration: "none" }}>Edit</Link>
              </Button>  
              <Button outline color="danger"
                onClick={() => deleteFromList(`/api/v1/achievements/${a.id}`, a.id, [achievements, setAchievements], [alerts, setAlerts], setMessage, setVisible)}>
                  Delete
              </Button>
            </>
          )}

        </td>
      </tr>
    );
  });

  const modal = getErrorModal(setVisible, visible, message);

  return (
    <div>
      <div className="admin-page-container">
        <h1 className="text-center">Achievements</h1>
        {modal}
        <div>
          <Table aria-label="achievements" className="mt-4">
            <thead>
              <tr>
                <th className="text-center">Name</th>
                <th className="text-center">Description</th>
                <th className="text-center">Image</th>
                <th className="text-center">Threshold</th>
                <th className="text-center">Metric</th>

                {/*Mostrar Actions solo si el usuario es ADMIN*/}
                {role[0] === "ADMIN" && (
                  <th className="text-center">Actions</th>
                )}
                
              </tr>
            </thead>
            <tbody>{achievementList}</tbody>
          </Table>

          {/*Mostrar el botón de crear solo si el usuario es ADMIN*/}      
          {role[0] === "ADMIN" && (
            <Button outline color="success" >
              <Link
                to={`/achievements/new`} className="btn sm"
                style={{ textDecoration: "none" }}>Create achievement</Link>
            </Button>
          )}
          
        </div>
      </div>
    </div>
  );
}
```
#### Problema que nos hizo realizar la refactorización
Se necesitaban dos clases para una solo función, donde dependiendo si eras administrador o jugador te mostraba la opción de crear un logro, editarlo o eliminarlo o no te mostraba nada.
#### Ventajas que presenta la nueva versión del código respecto de la versión original
Ahora solo se necesita una clase para ello y lo hace más legible. 

### Refactorización 2: 
En esta refactorización el metodo cambia la ficha salmon de una loseta Tile a otra, para ello tenía que buscar si ya estaba en alguna loseta para quitarlo, la busqueda al principio se hacía en el metodo directamente y se ha cambiado a hacerla atraves del service sin cargar todas las losetas.

#### Estado inicial del código
```
@Transactional
    public void moveSalmonToTile(Integer salmonId, Integer tileId){
        Salmon s = salmonRepository.getSalmonById(salmonId);
        Tile t = tileRepository.getTileById(tileId);
        List<Tile> tiles = tileRepository.findAll();
        Optional<Tile> tileWithSalmon = tiles.stream()
                                     .filter(x -> x.getSalmon() != null && x.getSalmon().getId() == salmonId)
                                     .findFirst();
        if(tileWithSalmon.isPresent()){
            List<Salmon> ls = tileWithSalmon.get().getSalmon(); 
            ls.removeIf(x -> x.getId() == salmonId); 
            tileWithSalmon.get().setSalmon(ls);
            save(tileWithSalmon.get());
        }
        List<Salmon> sal = t.getSalmon();
        sal.add(s);
        t.setSalmon(sal);
        save(t);
    }
```
#### Estado del código refactorizado
##### TileRepository
```
@Query("SELECT t FROM Tile t JOIN t.salmons s WHERE s.id = :id")
    Optional<Tile> findTileBySalmonId(@Param("id") int id) throws DataAccessException;
```
##### TileService
```
 @Transactional
    public void moveSalmonToTile(Integer salmonId, Integer tileId){
        Optional<Salmon> so = salmonRepository.getSalmonById(salmonId);
        Optional<Tile> to = tileRepository.getTileById(tileId);
        if (so.isEmpty() || to.isEmpty()) {
            throw new IllegalArgumentException("Salmón o loseta no encontrados");
        }
        if(to.get().getCapacity() > to.get().getSalmons().size()){
            Tile t = to.get();
            Salmon s = so.get();
            Optional<Tile> tileWithSalmon = tileRepository.findTileBySalmonId(salmonId);
            if(tileWithSalmon.isPresent()){
                Tile tWS = tileWithSalmon.get();
                List<Salmon> ls = tWS.getSalmons(); 
                ls.removeIf(x -> x.getId().equals(salmonId)); 
                tWS.setSalmons(ls);
                save(tWS);
            }
            List<Salmon> sal = t.getSalmons();
            sal.add(s); 
            t.setSalmons(sal);
            save(t);
        }else{
            throw new IllegalArgumentException("La loseta no tiene espacio suficiente");
        }
    }
```
#### Problema que nos hizo realizar la refactorización
Al hacer la busqueda cargando todas las Tile en memoria con tileRepository.findAll() para luego filtrar era muy ineficiente y más complejo.
#### Ventajas que presenta la nueva versión del código respecto de la versión original
Al crear un método en el repositorio que busque directamente el Tile con el salmonId, evita cargar y filtrar toda la lista de Tile innecesariamente, mejorando el rendimiento.

    
