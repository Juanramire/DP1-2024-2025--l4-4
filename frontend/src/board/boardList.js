import React, { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import tokenService from "../services/token.service";
import { Card, CardBody } from "reactstrap";
import getErrorModal from "../util/getErrorModal";
import '../static/css/board/board.css';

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
};

export default function BoardList() {
  const { boardId } = useParams();
  const [message, setMessage] = useState(null);
  const [visible, setVisible] = useState(false);
  const modal = getErrorModal(setVisible, visible, message);
  const [numberOfPlayers, setNumberOfPlayers] = useState([]);
  const [players, setPlayers] = useState([]);
  const [board, setBoard] = useState([]);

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
        setMessage("Error fetching players.");
        setVisible(true);
      });
  }, [boardId]);

  useEffect(() => {
    const initialBoard = [
      Array(5).fill(null),
      Array(6).fill(null),
      Array(5).fill(null),
    ];
    setBoard(initialBoard);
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

          {/* Renderizamos el número de jugadores con los colores*/}
          <div className="player-list">
            {Array.from({ length: numberOfPlayers }).map((_, index) => (
              <div 
                key={index} 
                className="player-card"
                style = {{ backgroundColor: getPlayerColor(players[index].colour) }}
              >
                {players[index].user ? players[index].user.username : "No Username"}
              </div>
            ))}
          </div>
        </CardBody>
      </Card>
    </div>
  );
}