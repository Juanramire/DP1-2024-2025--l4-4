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

  const handlePlay = (event) => {
    event.preventDefault();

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
        const boardId = data.id;
        localStorage.setItem('boardId', boardId); // Se guarda localmente para que sea accesible por los dos player
        navigate(`/board/${boardId}`);
        
      })
      .catch((error) => {
        setMessage("Error creating board.");
        setVisible(true);
      });
  };

  useEffect(() => {
    const interval = setInterval(() => {
      fetch(`/api/v1/matches/${matchId}/status`, {
        headers: {
          Authorization: `Bearer ${jwt}`,
        },
      })
        .then((response) => response.json())
        .then((status) => {
          if (status) {  // Aquí `status` es directamente el valor true o false
            clearInterval(interval); // Detiene el polling
            const storedBoardId = localStorage.getItem('boardId'); //saca la contante local que es accesible por los dos players
            navigate(`/board/${storedBoardId}`); // Redirige al tablero de la partida
          }
        })
        .catch((error) => {
          console.error("Error fetching match status:", error);
          setMessage("Error checking match status.");
          setVisible(true);
        });
    }, 5000); // Poll cada 5 segundos
  
    return () => clearInterval(interval); // Limpiar el intervalo cuando el componente se desmonte
  }, [matchId, navigate]);
  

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
