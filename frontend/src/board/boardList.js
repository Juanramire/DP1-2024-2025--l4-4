import React, { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import tokenService from "../services/token.service";
import { Button, Card, CardBody } from "reactstrap";
import getErrorModal from "../util/getErrorModal";
import '../static/css/board/board.css';

const jwt = tokenService.getLocalAccessToken();

export default function BoardList() {
  const { boardId } = useParams();
  const [board, setBoard] = useState([]);
  const [playerPosition, setPlayerPosition] = useState([0, 0]);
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
        console.log("Board data:", data);
      })
      .catch((error) => {
        console.error("Error fetching board data:", error);
        setMessage("There was an error fetching board data.");
        setVisible(true);
      });
  }, [boardId]);

  const handleCellClick = (rowIndex, colIndex) => {
    console.log(`Cell clicked: Row ${rowIndex}, Column ${colIndex}`);
    // Actualiza el estado o realiza otras acciones necesarias al hacer clic en una celda
  };

  return (
    <div className="board-page-container">
      {modal}

      
      <div className="circle"></div>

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
                    className={`board-cell ${playerPosition[0] === rowIndex &&
                        playerPosition[1] === colIndex
                        ? "player"
                        : ""
                      }`}
                    onClick={() => handleCellClick(rowIndex, colIndex)}
                  >
                  </button>
                ))}
              </div>
            ))}
          </div>
        </CardBody>
      </Card>
    </div>
  );
}
