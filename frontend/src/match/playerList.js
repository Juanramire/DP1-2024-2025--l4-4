import React, { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import tokenService from "../services/token.service";
import { Table, Card, CardBody } from "reactstrap";
import getErrorModal from "./../util/getErrorModal";

const jwt = tokenService.getLocalAccessToken();

export default function PlayerList() {
  const { matchId } = useParams(); // Obtener el matchId de la URL
  const [players, setPlayers] = useState([]);
  const [message, setMessage] = useState(null);
  const [visible, setVisible] = useState(false);
  const modal = getErrorModal(setVisible, visible, message);

  useEffect(() => {
    // Fetch the list of players in the match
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
        setPlayers(data); 
      })
      .catch((error) => {
        console.error("Error fetching players:", error);
        setMessage("There was an error fetching players.");
        setVisible(true);
      });
  }, [matchId]);

  return (
    <div className="player-list-container">
      {modal}
      <h2 className="text-center">Players in Match {matchId}</h2>
      <Card>
        <CardBody>
          <Table aria-label="players" className="mt-4">
            <thead>
              <tr>
                <th className="text-center">Player Name</th>
              </tr>
            </thead>
            <tbody>
              {players.map((player) => (
                <tr key={player.id}>
                  <td className="text-center">{player.name}</td>
                </tr>
              ))}
            </tbody>
          </Table>
        </CardBody>
      </Card>
    </div>
  );
}
