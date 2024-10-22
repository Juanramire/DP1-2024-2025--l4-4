import React from 'react';
import '../App.css';
import '../static/css/home/home.css';
import { Link } from "react-router-dom";

export default function Home() {
    return (
        <div className="home-page-container">
            <div className="hero-div">
                <div className="auth-button-intro">
                    {/* Usamos el componente Link para la navegación */}
                    <Link to="matches/new">
                    <button className="auth-button">CREATE GAME</button>
                    </Link>

                    <Link to="matches">
                    <button className="auth-button">JOIN GAME</button>
                    </Link>
                </div>
            </div>
        </div>
    );
}
