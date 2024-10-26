// src/components/JoinGame.js
import React, { useState } from 'react';
import { useHistory, useParams } from 'react-router-dom';

export default function JoinGame() {
    const [code, setCode] = useState('');
    const { gameId } = useParams(); // Obtiene el id del juego desde la URL
    const history = useHistory();

    const handleSubmit = (e) => {
        e.preventDefault();

        // Llama a la API para unirse al juego con el código ingresado
        fetch(`/api/v1/matches/${gameId}/join`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
            },
            body: JSON.stringify({ code }), // Envia el código como parte del cuerpo de la solicitud
        })
        .then((response) => {
            if (response.ok) {
                alert('Successfully joined the game');
                history.push('/matches'); // Redirige a la lista de partidas
            } else {
                alert('Failed to join. Check the code and try again.');
            }
        })
        .catch((error) => {
            console.error('Error joining game:', error);
            alert('Error joining the game.');
        });
    };

    return (
        <div className="join-game-container">
            <h2>Enter Game Code</h2>
            <form onSubmit={handleSubmit}>
                <input
                    type="text"
                    placeholder="Game Code"
                    value={code}
                    onChange={(e) => setCode(e.target.value)}
                    required
                />
                <button type="submit">Join Game</button>
            </form>
        </div>
    );
}
