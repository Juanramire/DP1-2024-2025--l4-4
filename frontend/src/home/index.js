import { React } from 'react';
import '../App.css';
import '../static/css/home/home.css';
import { Link } from "react-router-dom";
import tokenService from '../services/token.service';

export default function Home() {
    const jwt = tokenService.getLocalAccessToken();

    return (
        
        <div className="home-page-container">
            {jwt && (
            <div className="hero-div" >
                <div className="auth-button-intro">
                    <Link to="matches/new">
                        <button className="auth-button">CREATE GAME</button>
                    </Link>          
                    <Link to="matches">
                        <button className="auth-button">JOIN GAME</button>
                    </Link>
                </div>
            </div>
            )}
        </div>
    );
}