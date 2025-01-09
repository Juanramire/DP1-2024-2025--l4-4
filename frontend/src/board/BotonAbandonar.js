import React from 'react';
import { useNavigate } from 'react-router-dom';

const BotonAbandonar = () => {
  const navigate = useNavigate();

  const handleAbandonar = () => {
    // Lógica para abandonar la partida
    navigate('/'); // Redirigir a la página principal o a la página deseada
  };

  return (
    <button className="leave-game-button" onClick={handleAbandonar}>
      Abandonar Partida
    </button>
  );
};

export default BotonAbandonar;