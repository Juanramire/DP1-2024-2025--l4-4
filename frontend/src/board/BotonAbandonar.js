import React from 'react';
import { useNavigate } from 'react-router-dom';

export default function BotonAbandonar() {
    const navigate = useNavigate(); // Hook para navegar

    const handleClick = () => {
        navigate('/matches'); // Navegar a la ruta /matches
    };

    return (
        <button className="btn btn-danger" onClick={handleClick}>
            Abandonar partida
        </button>
    );
}