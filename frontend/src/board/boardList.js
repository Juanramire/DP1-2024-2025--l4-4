import React, { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import tokenService from "../services/token.service";
import { Card, CardBody } from "reactstrap";
import getErrorModal from "../util/getErrorModal";
import '../static/css/board/board.css';

const jwt = tokenService.getLocalAccessToken();

const colors = ["green", "red", "white", "yellow", "purple"];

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
  const [tileStack, setTileStack] = useState([]);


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

  useEffect(() => {
    // Inicializa la pila de losetas
    const initialTileStack = ["Tile1", "Tile2", "Tile3", "Tile4", "Tile5"];
    setTileStack(initialTileStack);
  }, []);

  const handleCellClick = (rowIndex, colIndex) => {
    console.log(`Cell clicked: Row ${rowIndex}, Column ${colIndex}`);
  };

  const handleTileClick = (tile) => {
    console.log(`Tile clicked: ${tile}`);
  };

  const handleCellDrop = (e, rowIndex, colIndex) => {
    const tile = e.dataTransfer.getData("tile");
    const newBoard = [...board];
    newBoard[rowIndex][colIndex] = tile;
    setBoard(newBoard);
  };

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
                className="board-cell"
                onClick={() => handleCellClick(rowIndex, colIndex)}
                onDrop={(e) => handleCellDrop(e, rowIndex, colIndex)}
                onDragOver={handleDragOver}
              >
                {cell}
              </div>
            ))}
          </div>
        ))}
        {/* Renderizamos el número de jugadores con los colores*/}
        <div className="player-list">
          {Array.from({ length: numberOfPlayers }).map((_, index) => (
            <div
              key={index}
              className="player-card"
              style={{ backgroundColor: getPlayerColor(players[index].colour) }}
            >
              {players[index].user ? players[index].user.username : "No Username"}
            </div>
          ))}
        </div>
      </div>
      <div className="tile-stack">
        {tileStack.map((tile, index) => (
          <div
            key={index}
            className="tile"
            onClick={() => handleTileClick(tile)}
            draggable
            onDragStart={(e) => e.dataTransfer.setData("tile", tile)}
          >
            {tile}
          </div>
        ))}
      </div>
    </div>
  );
}