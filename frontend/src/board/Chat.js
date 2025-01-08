import '../static/css/board/chat.css';
import { useState } from 'react';
import { useEffect } from 'react';
import { useParams } from "react-router-dom";
import tokenService from "../services/token.service";

const jwt = tokenService.getLocalAccessToken();

export default function Chat() {
    // Otros estados existentes
    const [chatMessages, setChatMessages] = useState([]); // Almacena los mensajes del chat
    const [newMessage, setNewMessage] = useState(""); // Almacena el mensaje que escribe el usuario
    const { boardId } = useParams(); // Obtiene el ID del tablero de la URL
    const { playerId } = useParams();
    const [message, setMessage] = useState(null);
    const [visible, setVisible] = useState(false);

    // Polling para obtener los mensajes del chat
    useEffect(() => {
        const interval = setInterval(() => {
            fetch(`/api/v1/board/${boardId}/chat`, {
                headers: {
                    Authorization: `Bearer ${jwt}`,
                },
            })
                .then((response) => {
                    if (!response.ok) {
                        throw new Error("Failed to fetch chat messages");
                    }
                    return response.json();
                })
                .then((messages) => {
                    setChatMessages(messages);
                })
                .catch((error) => {
                    console.error("Error fetching chat messages:", error);
                });
        }, 1000); // Poll cada 1 segundo

        return () => clearInterval(interval); // Limpia el intervalo cuando el componente se desmonte
    }, [boardId]);

    // Función para enviar un mensaje al chat
    const sendMessage = (e) => {
        e.preventDefault();
        if (!newMessage.trim()) return;

        fetch(`/api/v1/board/${boardId}/sendChat?message=${newMessage}`, {
            method: "POST",
            headers: {
                Authorization: `Bearer ${jwt}`,
                "Content-Type": "application/json",
            },
            body: JSON.stringify({ playerId, message: newMessage }),
        })
            .then((response) => {
                if (!response.ok) {
                    throw new Error("Failed to send message");
                }
                return response.json();
            })
            .then((message) => {
                setChatMessages((prevMessages) => [...prevMessages, message]); // Añade el mensaje enviado al estado
                setNewMessage(""); // Limpia el campo de entrada
            })
            .catch((error) => {
                console.error("Error sending message:", error);
                setMessage("Error sending message.");
                setVisible(true);
            });
    };

    return (
        <div className="board-page-container">
            {/* Otros componentes */}

            {/* Chat Section */}
            <div className="chat-container">
                <div className="chat-messages">
                    {chatMessages.map((msg, index) => (
                        <div key={index} className="chat-message">
                            <strong>{msg.player.user.username}: </strong>
                            <span>{msg.message}</span>
                        </div>
                    ))}
                </div>
                <form className="chat-input-form" onSubmit={sendMessage}>
                    <input
                        type="text"
                        value={newMessage}
                        onChange={(e) => setNewMessage(e.target.value)}
                        placeholder="Escribe tu mensaje..."
                        className="chat-input"
                    />
                    <button type="submit" className="chat-send-button">
                        Enviar
                    </button>
                </form>
            </div>

            {/* Otros componentes */}
        </div>
    );
}
