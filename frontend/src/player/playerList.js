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

  const currentUser = tokenService.getUser();
  const currentUserId = currentUser ? currentUser.id : null; // Verifica si currentUser no es null

  const [players, setPlayers] = useFetchState(
    [],
    `/api/v1/matches/${matchId}/players`,
    tokenService.getLocalAccessToken(),
    setMessage,
    setVisible
  );

  const [readyPlayers, setReadyPlayers] = useState({}); // Estado para jugadores listos

  useEffect(() => {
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
      .then((data) => setMatchName(data.name))
      .catch((error) => {
        setMessage("Error fetching match details.");
        setVisible(true);
      });
  }, [matchId]);

  const handleReady = (playerId) => {
    // Cambia el estado del jugador a listo
    setReadyPlayers((prev) => ({
      ...prev,
      [playerId]: !prev[playerId], // Alterna el estado (true/false)
    }));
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
                    <td
                      className="text-center"
                      style={{
                        color: readyPlayers[player.id] ? "green" : "black", // Cambia el color a verde si está listo
                      }}
                    >
                      {player.user ? player.user.username : "No Username"}
                    </td>
                    <td className="text-center">
                      {<Button
                        size="sm"
                        color={readyPlayers[player.id] ? "success" : "secondary"} // Cambia el color del botón
                        onClick={() => handleReady(player.id)} // Marca al jugador como listo
                      >
                        {readyPlayers[player.id] ? "Ready" : "Listo"}
                      </Button>}
                    </td>
                  </tr>
                ))}
              </tbody>
            </Table>
          </CardBody>
        </Card>
        <div className="text-center mt-3">
          <Button
            size="lg"
            style={{ backgroundColor: "darkblue", borderColor: "darkblue" }}
            onClick={() => navigate(`/board/${matchId}`)}
          >
            Play
          </Button>
        </div>
      </div>
    </div>
  );
}
