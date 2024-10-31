import React, { useEffect, useState } from "react";
import { useParams, useNavigate } from "react-router-dom";
import tokenService from "../services/token.service";
import { Form, Input, Label } from "reactstrap";
import getErrorModal from "./../util/getErrorModal";

const jwt = tokenService.getLocalAccessToken();

export default function JoinMatch() {
  const { matchId } = useParams(); // Obtener el matchId de la URL
  const [match, setMatch] = useState({ code: "", isPublic: false });
  const [enteredCode, setEnteredCode] = useState("");
  const [message, setMessage] = useState(null);
  const [visible, setVisible] = useState(false);
  const modal = getErrorModal(setVisible, visible, message);
  const navigate = useNavigate();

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
      .then((data) => {
        setMatch(data);
        if (!data.code) {
          // Redirigir automáticamente si la partida es pública
          navigate(`/matches/${matchId}/players`);
        }
      })
      .catch((error) => {
        console.error("Error fetching match details:", error);
        setMessage("There was an error fetching match details.");
        setVisible(true);
      });
  }, [matchId, navigate]);

  const handleSubmit = (event) => {
    event.preventDefault();
    if (!match.isPublic && enteredCode !== match.code) {
      setMessage("Invalid code! Please check and try again.");
      setVisible(true);
      return; // Salir de la función si el código no coincide
    }
    fetch(`/api/v1/matches/${matchId}/join`, {
      method: "POST",
      headers: {
        Authorization: `Bearer ${jwt}`,
        "Content-Type": "application/json",
      },
      body: JSON.stringify({ code: match.isPublic ? null : enteredCode }), // En partidas públicas no se envía el código
    })
      .then((response) => {
        if (response.ok) {
          // Redirigir a la lista de jugadores después de unirse
          navigate(`/matches/${matchId}/players`);
        } else {
          alert("Invalid code!"); // Mensaje de error si el código es incorrecto
        }
      })
      .catch((error) => {
        console.error("Error joining match:", error);
        alert("There was an error joining the match.");
      });
  };

  return (
    <div className="auth-page-container">
      <h2 className="text-center">{match.name}</h2>
      <div className="auth-form-container">
        {modal}
        {!match.isPublic && ( // Solo mostrar el formulario si la partida no es pública
          <Form onSubmit={handleSubmit}>
            {match.code && (
              <div className="custom-form-input">
                <Label for="code" className="custom-form-input-label">Enter Match Code</Label>
                <Input
                  type="text"
                  required={!!match.code}
                  name="code"
                  id="code"
                  value={enteredCode} //Usarlo en vez de match.code
                  onChange={(e) => setEnteredCode(e.target.value)} // Actualizar enteredCode en lugar de match.code
                  className="custom-input"
                />
              </div>
            )}
            <div className="custom-button-row">
              <button className="auth-button">Join</button>
            </div>
          </Form>
        )}
      </div>
    </div>
  );
}
