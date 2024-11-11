import React, { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import tokenService from "../services/token.service";
import { Button, Card, CardBody } from "reactstrap";
import getErrorModal from "../util/getErrorModal";
import '../static/css/board/board.css';

const jwt = tokenService.getLocalAccessToken();

function getRandomColor() {
  const letters = '0123456789ABCDEF';
  let color = '#';
  for (let i = 0; i < 6; i++) {
    color += letters[Math.floor(Math.random() * 16)];
  }
  return color;
}

export default function BoardList() {
  const { boardId } = useParams();
  const [board, setBoard] = useState([]);
  const [numberOfPlayers, setNumberOfPlayers] = useState(0);
  const [playerColors, setPlayerColors] = useState([]); // Array de colores para los jugadores
  const [message, setMessage] = useState(null);
  const [visible, setVisible] = useState(false);
  const modal = getErrorModal(setVisible, visible, message);

  useEffect(() => {
    const initialBoard = [
      Array(5).fill(null),
      Array(6).fill(null),
      Array(5).fill(null),
    ];
    setBoard(initialBoard);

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
        setBoard(data.board || initialBoard);
        setNumberOfPlayers(data.match.numberOfPlayers);

        // Generamos un color aleatorio para cada jugador
        const colors = Array.from({ length: data.match.numberOfPlayers }, () => getRandomColor());
        setPlayerColors(colors);
      })
      .catch((error) => {
        console.error("Error fetching board data:", error);
        setMessage("There was an error fetching board data.");
        setVisible(true);
      });
  }, [boardId]);

  const handleCellClick = (rowIndex, colIndex) => {
    console.log(`Cell clicked: Row ${rowIndex}, Column ${colIndex}`);
  };

  return (
    <div className="board-page-container">
      {modal}
      <Card>
        <CardBody>
          <div className="board-grid">
            {board.map((row, rowIndex) => (
              <div
                key={rowIndex}
                className="board-row"
                style={{ "--offset": rowIndex % 2 }}
              >
                {row.map((cell, colIndex) => (
                  <button
                    key={colIndex}
                    className="board-cell"
                    onClick={() => handleCellClick(rowIndex, colIndex)}
                  >
                  </button>
                ))}
              </div>
            ))}
          </div>

          {/* Renderizamos el número de jugadores con colores aleatorios */}
          <div className="player-list">
            {Array.from({ length: numberOfPlayers }).map((_, index) => (
              <div
                key={index}
                className="player-card"
                style={{ backgroundColor: playerColors[index] }} // Aplicamos el color aleatorio
              >
                Player {index + 1}
              </div>
            ))}
          </div>
        </CardBody>
      </Card>
    </div>
  );
}