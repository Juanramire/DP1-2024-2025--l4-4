import React, { useEffect, useState } from "react";
import { useParams, useNavigate } from "react-router-dom";
import tokenService from "../services/token.service";
import { Table, Card, CardBody, Button } from "reactstrap";
import getErrorModal from "../util/getErrorModal";
import useFetchState from "../util/useFetchState";

const jwt = tokenService.getLocalAccessToken();

export default function PlayerList() {
  const { matchId } = useParams();
  const navigate = useNavigate();
  const [matchName, setMatchName] = useState("");
  const [message, setMessage] = useState(null);
  const [visible, setVisible] = useState(false);
  const modal = getErrorModal(setVisible, visible, message);
  const [players, setPlayers] = useFetchState(
    [],
    `/api/v1/matches/${matchId}/players`,
    tokenService.getLocalAccessToken(),
    setMessage,
    setVisible
  );

  useEffect(() => {
    // Obtener el nombre de la partida
    fetch(`/api/v1/matches/${matchId}`, {
      headers: {
        Authorization: `Bearer ${jwt}`,
      },
    })
      .then((response) => {
        if (!response.ok) {
          throw new Error("Failed to fetch match details");
        }
        return response.json();
      })
      .then((data) => {
        setMatchName(data.name);
      })
      .catch((error) => {
        console.error("Error fetching match details:", error);
        setMessage("There was an error fetching match details.");
        setVisible(true);
      });

    // Obtener la lista de jugadores
    fetch(`/api/v1/matches/${matchId}/players`, {
      headers: {
        Authorization: `Bearer ${jwt}`,
      },
    })
      .then((response) => {
        if (!response.ok) {
          throw new Error("Failed to fetch players");
        }
        return response.json();
      })
      .then((data) => {
        console.log("Data received from API:", data);
        setPlayers(data);
      })
      .catch((error) => {
        console.error("Error fetching players:", error);
        setMessage("There was an error fetching players.");
        setVisible(true);
      });
  }, [matchId]);

  const handlePlay = (event) => {
    event.preventDefault();
    
    // Crear el board en la base de datos a partir del matchId de la URL (createBoard del BoardController)
    fetch(`/api/v1/board/${matchId}`, {
      method: "POST",
      headers: {
        Authorization: `Bearer ${jwt}`,
        "Content-Type": "application/json",
      },
    })
      .then((response) => {
        if (!response.ok) {
          throw new Error("Failed to create board");
        }
        return response.json();
      })
      .then((data) => {
        //Navega a ese board que ya ha cerado
        const boardId = data.id;
        navigate(`/board/${boardId}`);
      })
      .catch((error) => {
        console.error("Error creating board:", error);
        setMessage("There was an error creating the board.");
        setVisible(true);
      });
  };

  return (
    <div className="matchList-page-container">
      {modal}
      <div className="match-list-box">
        <h2 className="text-center">{matchName}</h2>
        <Card>
          <CardBody>
            <Table aria-label="players" className="mt-4">
              <tbody>
                {players.map((player) => (
                  <tr key={player.id}>
                    <td className="text-center">
                      {player.user ? player.user.username : "No Username"}
                    </td>
                  </tr>
                ))}
              </tbody>
            </Table>
          </CardBody>
        </Card>
        <div className="text-center mt-3">
          <Button color="primary" onClick={handlePlay}>
            Play
          </Button>
        </div>
      </div>
    </div>
  );
}
