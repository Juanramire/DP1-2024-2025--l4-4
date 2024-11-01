import React, { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import tokenService from "../services/token.service";
import { Table, Card, CardBody } from "reactstrap";
import getErrorModal from "../util/getErrorModal";
import useFetchState from "../util/useFetchState";

const jwt = tokenService.getLocalAccessToken();

export default function PlayerList() {
  const { matchId } = useParams();
  const [matchName, setMatchName] = useState(""); // Nuevo estado para el nombre de la partida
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
        setMatchName(data.name); // Guardar el nombre de la partida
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
        console.log("Data received from API:", data); // Verificar datos
        setPlayers(data);
      })
      .catch((error) => {
        console.error("Error fetching players:", error);
        setMessage("There was an error fetching players.");
        setVisible(true);
      });
  }, [matchId]);

  console.log("Players in state:", players); // Verificar el estado de `players`

  return (
    <div className="matchList-page-container">
      {modal}
      <div className="match-list-box">
        <h2 className="text-center">{matchName}</h2> {/* Mostrar el nombre de la partida */}
        <Card>
          <CardBody>
            <Table aria-label="players" className="mt-4">
              <tbody>
                {players.map((player) => (
                  <tr key={player.id}>
                    <td className="text-center">
                      {player.user ? player.user.username : "No Username"} {/* Mostrar el nombre del usuario */}
                    </td>
                  </tr>
                ))}
              </tbody>
            </Table>
          </CardBody>
        </Card>
      </div>
    </div>
  );
}
