import React, { useEffect, useState } from "react";
import { useParams, useNavigate } from "react-router-dom";
import tokenService from "../services/token.service";
import { Form, Input, Label } from "reactstrap";
import getErrorModal from "./../util/getErrorModal";

const jwt = tokenService.getLocalAccessToken();

export default function JoinMatch() {
  const { matchId } = useParams(); // Obtener el matchId de la URL
  const [match, setMatch] = useState({ code: "" });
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
      })
      .catch((error) => {
        console.error("Error fetching match details:", error);
        setMessage("There was an error fetching match details.");
        setVisible(true);
      });
  }, [matchId]);

  const handleSubmit = (event) => {
    event.preventDefault();

    
    fetch(`/api/v1/matches/${matchId}/join`, {
      method: "POST",
      headers: {
        Authorization: `Bearer ${jwt}`,
        "Content-Type": "application/json",
      },
      body: JSON.stringify({ code: match.code }), 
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
      <h2 className="text-center">Join Match {matchId}</h2>
      <div className="auth-form-container">
        {modal}
        <Form onSubmit={handleSubmit}>
          {match.code && ( // Solo mostrar el campo de código si existe
            <div className="custom-form-input">
              <Label for="code" className="custom-form-input-label">Enter Match Code</Label>
              <Input
                type="text"
                required={!!match.code} // Requerido solo si el código existe
                name="code"
                id="code"
                value={match.code || ""}
                onChange={(e) => setMatch({ ...match, code: e.target.value })}
                className="custom-input"
              />
            </div>
          )}
          <div className="custom-button-row">
            <button className="auth-button">Join</button>
          </div>
        </Form>
      </div>
    </div>
  );
}
