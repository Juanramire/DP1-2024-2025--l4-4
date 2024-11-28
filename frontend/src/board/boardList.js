import React, { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import tokenService from "../services/token.service";
import getErrorModal from "../util/getErrorModal";
import '../static/css/board/board.css';
import useFetchState from "../util/useFetchState";

const jwt = tokenService.getLocalAccessToken();

const getPlayerColor = (colour) => {
  switch (colour) {
    case "GREEN":
      return "#90ee90"; // Light green
    case "RED":
      return "#ffcccb"; // Light red
    case "BLUE":
      return "#add8e6"; // Light blue
    case "YELLOW":
      return "#ffffe0"; // Light yellow
    case "ORANGE":
      return "#ffdab9"; // Light orange
    default:
      return "black";
  }
}

export default function BoardList() {
  const { boardId } = useParams();
  const [message, setMessage] = useState(null);
  const [visible, setVisible] = useState(false);
  const modal = getErrorModal(setVisible, visible, message);
  const [numberOfPlayers, setNumberOfPlayers] = useState([]);
  const [players, setPlayers] = useState([]);
  const [board, setBoard] = useState([]);
  const [currentTurn, setCurrentTurn] = useFetchState(
    [],
    `/api/v1/board/${boardId}/turno`,
    tokenService.getLocalAccessToken(),
    setMessage,
    setVisible
  );

  const [tileStack, setTileStack] = useState([]);

   // Obtiene el tablero
   useEffect(() => {
    const initialBoard = [
      Array(8).fill(null),
      Array(9).fill(null),
      Array(8).fill(null),
    ];
    setBoard(initialBoard);
  }, [boardId]);

  // Obtiene la tileStack
  useEffect(() => {
    fetch(`/api/v1/tileStack/${boardId}/board`, {
      headers: {
        Authorization: `Bearer ${jwt}`,
      },
    })
    .then((response) => {
      if (!response.ok) {
        throw new Error("Failed to search tileStack");
      }
      return response.json();
    })
    .then((data) => {
      setTileStack(data);
    })
    .catch((error) => {
      console.error("Error searching tileStack:", error);
      setMessage("Error searching tileStack.");
      setVisible(true);
    });
  }, [currentTurn, boardId]);

  // Obtiene los jugadores
  useEffect(() => {
      fetch(`/api/v1/board/${boardId}`, {
        headers: {
          Authorization: `Bearer ${jwt}`,
        },
      })
        .then((response) => response.json())
        .then((data) => {
          setPlayers(data.match.players);
          setNumberOfPlayers(data.match.players.length);
        })
        .catch((error) => {
          setMessage("Error fetching players." + error);
          setVisible(true);
        });
  }, [boardId]);

  // Función para colocar la tile en el tablero y crearla
  const handleCellDrop = (e, rowIndex, colIndex) => {
    const tileImage = e.dataTransfer.getData("tileImage");
    const newBoard = [...board];
    newBoard[rowIndex][colIndex] = {  image: tileImage };
    setBoard(newBoard);

    // Llamada a la API para crear la tile
    fetch(`/api/v1/tile/${boardId}`, {
      method: "POST",
      headers: {
        Authorization: `Bearer ${jwt}`,
        "Content-Type": "application/json",
      },
      body: JSON.stringify({
        tileStack: {
          id: tileStack.id,
          type: tileStack.type,
          image: tileStack.image,
          used: tileStack.used,
          board: tileStack.board,
        },
        capacity: players.length,
        image: tileStack.image,
        type: tileStack.image === "/loseta_agua.png" ? "WATER" : tileStack.image === "/aguila.png" ? "EAGLE" : 
        tileStack.image === "/roca.png" ? "ROCK" : tileStack.image === "/garza.png" ? "HERON" : tileStack.image === "/salto_agua.png" ? "WATERFALL" : 
        "BEAR",
        x: colIndex,
        y: rowIndex,
      }),
    })
      .then((response) => {
        if (!response.ok) {
          throw new Error("Failed to create tile");
        }
        return response.json();
      })
      .then((data) => {
        console.log("Tile created:", data);
      })
      .catch((error) => {
        console.error("Error creating tile:", error);
        setMessage("Error creating tile.");
        setVisible(true);
      });

      // Actualiza la tileStack
      fetch(`/api/v1/tileStack/${tileStack.id}`, {
        method: "PUT",
        headers: {
          Authorization: `Bearer ${jwt}`,
          "Content-Type": "application/json",
        },
        body: JSON.stringify({
          used: true,
        }),
      })
        .then((response) => {
          if (!response.ok) {
            throw new Error("Failed to update tileStack");
          }
          return response.text().then((text) => {
            return text ? JSON.parse(text) : {};
          });
        })
        .then((data) => {
          console.log("TileStack updated:", data);
        })
        .catch((error) => {
          setMessage("Error updating match." + error);
          setVisible(true);
        });     
  };

  // Polling para obtener las tiles del board
  useEffect(() => {
    const interval = setInterval(() => {
      fetch(`/api/v1/tile/board/${boardId}`, {
        headers: {
          Authorization: `Bearer ${jwt}`,
        },
      })
        .then((response) => {
          if (!response.ok) {
            throw new Error("Failed to fetch tiles");
          }
          return response.json();
        })
        .then((tiles) => {
          const newBoard = [...board];
          tiles.forEach((tile) => {
            newBoard[tile.y][tile.x] = tile;
          });
          setBoard(newBoard);
        })
        .catch((error) => {
          console.error("Error fetching tiles:", error);
        });
    }, 1000); // Poll cada 1 segundo

    return () => clearInterval(interval); // Limpiar el intervalo cuando el componente se desmonte
  }, [boardId, board]);

  // Función para permitir el drag de la tile (desde la tileStack)
  const handleDragStart = (e, tile) => {
    e.dataTransfer.setData("tileImage", tile.image);
  };

  // Función para permitir el drop de la tile
  const handleDragOver = (e) => {
    e.preventDefault();
  };

  return (
    <div className="board-page-container">
      {modal}
      <div className="board-grid">
        {board.map((row, rowIndex) => (
          <div key={rowIndex} className="board-row">
            {row.map((cell, colIndex) => (
              <div
                key={colIndex}
                className={`board-cell ${(colIndex === 0) || (colIndex ===1 && rowIndex ===1) ? 'water-tile' : ''}`}
                onDrop={(e) => handleCellDrop(e, rowIndex, colIndex)}
                onDragOver={handleDragOver}
              >
                {cell && <img src={cell.image} alt={`Tile ${cell.id}`} className="tile-image" />}
              </div>
            ))}
          </div>
        ))}

        {/* Renderizamos los jugadores con los colores*/}
        <div className="player-list">
          {Array.from({ length: numberOfPlayers }).map((_, index) => (
            <div
              key={index}
              className={`player-card ${index === currentTurn ? 'current-turn' : ''}`}
              style={{ backgroundColor: getPlayerColor(players[index].colour) }}
            >
              {players[index].user ? players[index].user.username : "No Username"}
              {index === currentTurn && '*'}
            </div>
          ))}
        </div>
      </div>
        
        <div className="tile-stack">
            <img
              key={tileStack.id}
              src= {tileStack.image}
              alt="TileStack"
              draggable
              onDragStart={(e) => handleDragStart(e, tileStack)}
              className="tile-image"
            />
      </div>
    </div>
  );
}