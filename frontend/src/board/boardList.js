// src/components/BoardList.js
import React, { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import tokenService from "../services/token.service";
import { Button, Card, CardBody } from "reactstrap";
import getErrorModal from "../util/getErrorModal";

const jwt = tokenService.getLocalAccessToken();

export default function BoardList() {
  const { boardId } = useParams(); // Cambiado a `boardId`
  const [board, setBoard] = useState([]);
  const [playerPosition, setPlayerPosition] = useState([0, 0]);
  const [message, setMessage] = useState(null);
  const [visible, setVisible] = useState(false);
  const modal = getErrorModal(setVisible, visible, message);

  useEffect(() => {
    // Inicializar el tablero
    const initialBoard = Array(5).fill(Array(5).fill(null));
    setBoard(initialBoard);

    // Obtener datos del tablero usando `boardId`
    fetch(`/api/v1/board/${boardId}`, {
      headers: {
        Authorization: `Bearer ${jwt}`,
      },
    })
      .then((response) => {
        if (!response.ok) {
          throw new Error("Failed to fetch board data");
        }
        return response.json();
      })
      .then((data) => {
        console.log("Board data:", data);
        // Configurar el tablero según los datos recibidos, si es necesario
      })
      .catch((error) => {
        console.error("Error fetching board data:", error);
        setMessage("There was an error fetching board data.");
        setVisible(true);
      });
  }, [boardId]);

  // Función para mover al jugador en el tablero
  const movePlayer = (direction) => {
    setPlayerPosition(([x, y]) => {
      switch (direction) {
        case "up":
          return [Math.max(x - 1, 0), y];
        case "down":
          return [Math.min(x + 1, board.length - 1), y];
        case "left":
          return [x, Math.max(y - 1, 0)];
        case "right":
          return [x, Math.min(y + 1, board[0].length - 1)];
        default:
          return [x, y];
      }
    });
  };

  return (
    <div className="board-page-container">
      {modal}
      <h2 className="text-center">Board for Match {boardId}</h2>
      <Card>
        <CardBody>
          {/* Renderizar el tablero como una cuadrícula */}
          <div className="board-grid">
            {board.map((row, rowIndex) => (
              <div key={rowIndex} className="board-row">
                {row.map((cell, colIndex) => (
                  <div
                    key={colIndex}
                    className={`board-cell ${
                      playerPosition[0] === rowIndex &&
                      playerPosition[1] === colIndex
                        ? "player"
                        : ""
                    }`}
                  >
                    {playerPosition[0] === rowIndex &&
                    playerPosition[1] === colIndex
                      ? "P"
                      : ""}
                  </div>
                ))}
              </div>
            ))}
          </div>
          {/* Controles para mover al jugador */}
          <div className="controls text-center mt-3">
            <Button color="primary" onClick={() => movePlayer("up")}>
              Up
            </Button>
            <Button color="primary" onClick={() => movePlayer("down")}>
              Down
            </Button>
            <Button color="primary" onClick={() => movePlayer("left")}>
              Left
            </Button>
            <Button color="primary" onClick={() => movePlayer("right")}>
              Right
            </Button>
          </div>
        </CardBody>
      </Card>
    </div>
  );
}
