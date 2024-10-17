import React from 'react';
import '../App.css';
import '../static/css/home/home.css';



export default function Home() {
    return (
        <div className="home-page-container">
            <div className="hero-div">
                <div className='auth-button-intro'>
                    <button className="auth-button">CREATE GAME</button>
                    <button className="auth-button">JOIN GAME</button>
                </div>
                
            </div>
        </div>
    );
}