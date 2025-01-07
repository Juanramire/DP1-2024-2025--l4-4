import { useState, useEffect } from "react";
import tokenService from '../services/token.service';

export default function FriendList() {
    const [friendName, setFriendName] = useState('');
    const [friends, setFriends] = useState([]);
    const [message, setMessage] = useState('');

    // Cargar lista de amigos al montar el componente
    useEffect(() => {
        const fetchFriends = async () => {
            try {
                const jwt = tokenService.getLocalAccessToken();

                const response = await fetch(`/api/users/friends`, {
                    method: 'GET',
                    headers: {
                        'Authorization': `Bearer ${jwt}`,
                    },
                });

                if (response.ok) {
                    const data = await response.json();
                    setFriends(data); // Actualiza la lista de amigos en el estado
                } else {
                    setMessage('Error al cargar la lista de amigos.');
                }
            } catch (error) {
                setMessage('Error al conectar con el servidor.');
            }
        };

        fetchFriends();
    }, []); // Ejecuta solo al montar el componente

    // Función para agregar un amigo
    const handleAddFriend = async () => {
        if (!friendName.trim()) {
            setMessage('Por favor, introduce el nombre del amigo.');
            return;
        }

        try {
            const jwt = tokenService.getLocalAccessToken();

            const response = await fetch(`/api/users/friends/${friendName}`, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                    'Authorization': `Bearer ${jwt}`,
                },
            });

            if (response.ok) {
                const newFriend = await response.json(); // Recibe el nuevo amigo del backend
                setFriends((prevFriends) => [...prevFriends, newFriend]); // Añade el nuevo amigo a la lista existente
                setMessage(`Amigo ${friendName} agregado exitosamente.`);
                setFriendName(''); // Limpia el input
            } else {
                const errorData = await response.json();
                setMessage(`Error: ${errorData.message || 'No se pudo agregar el amigo.'}`);
            }
        } catch (error) {
            setMessage('Error al conectar con el servidor.');
        }
    };

    return (
        <div style={{ padding: '20px', maxWidth: '400px', margin: '0 auto' }}>
            <h1>Gestión de Amigos</h1>
            <input
                type="text"
                placeholder="Nombre del amigo"
                value={friendName}
                onChange={(e) => setFriendName(e.target.value)}
                style={{ width: '100%', padding: '10px', marginBottom: '10px' }}
            />
            <button
                onClick={handleAddFriend}
                style={{
                    width: '100%',
                    padding: '10px',
                    backgroundColor: '#007BFF',
                    color: 'white',
                    border: 'none',
                    cursor: 'pointer',
                }}
            >
                Añadir Amigo
            </button>
            {message && <p style={{ marginTop: '10px', color: 'red' }}>{message}</p>}

            <h2>Lista de Amigos</h2>
            <ul style={{ padding: '0', listStyle: 'none' }}>
                {friends.length > 0 ? (
                    friends.map((friend) => (
                        <li key={friend.id} style={{ padding: '5px 0', borderBottom: '1px solid #ccc' }}>
                            {friend.username}
                        </li>
                    ))
                ) : (
                    <p>No tienes amigos en tu lista.</p>
                )}
            </ul>
        </div>
    );
};



