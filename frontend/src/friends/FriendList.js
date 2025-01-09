import { useState, useEffect } from "react";
import tokenService from "../services/token.service";
import { useNavigate, useParams } from 'react-router-dom';


const jwt = tokenService.getLocalAccessToken();


export default function FriendList() {
    const [userName, setUserName] = useState('');
    const [friends, setFriends] = useState([]);
    const [invitations, setInvitations] = useState([]);
    const [matchInvitations, setMatchInvitations] = useState([]);
    const [message, setMessage] = useState('');
    const navigate = useNavigate();
    const { matchId } = useParams();

    // Cargar lista de amigos al montar el componente
    useEffect(() => {
        const interval = setInterval(() => {
            const fetchFriends = async () => {
                try {
                    const response = await fetch(`/api/v1/users/friends`, {
                        method: 'GET',
                        headers: {
                            'Authorization': `Bearer ${jwt}`,
                        },
                    });

                    if (response.ok) {
                        const data = await response.json();
                        setFriends(data); // Actualiza la lista de amigos en el estado
                    } else if (response.status === 404) {
                        setMessage('Usuario no encontrado.');
                    } else {
                        setMessage('Error al cargar la lista de amigos.');
                    }
                } catch (error) {
                    setMessage('Error al conectar con el servidor.');
                }
            };

            const fetchInvitations = async () => {
                try {
                    const response = await fetch(`/api/v1/users/friendsInvitation`, {
                        method: 'GET',
                        headers: {
                            'Authorization': `Bearer ${jwt}`,
                        },
                    });

                    if (response.ok) {
                        const data = await response.json();
                        setInvitations(data); // Actualiza la lista de invitaciones en el estado
                    } else if (response.status === 404) {
                        setMessage('Usuario no encontrado.');
                    } else {
                        setMessage('Error al cargar las invitaciones.');
                    }
                } catch (error) {
                    setMessage('Error al conectar con el servidor.');
                }
            };

            const fetchMatchInvitations = async () => {
                try {
                    const response = await fetch(`/api/v1/users/matchInvitation`, {
                        method: 'GET',
                        headers: {
                            'Authorization': `Bearer ${jwt}`,
                        },
                    });

                    if (response.ok) {
                        const data = await response.json();
                        setMatchInvitations(data); // Actualiza la lista de invitaciones en el estado
                    } else if (response.status === 404) {
                        setMessage('Usuario no encontrado.');
                    } else {
                        setMessage('Error al cargar las invitaciones.');
                    }
                } catch (error) {
                    setMessage('Error al conectar con el servidor.');
                }
            };

            fetchFriends();
            fetchInvitations();
            fetchMatchInvitations();
        }, 1000); // Ejecuta cada 1 segundo

        return () => clearInterval(interval); // Limpia el intervalo al desmontar
    }, []);

    // Función para agregar un amigo
    const handleAddInvitation = async () => {
        if (!userName.trim()) {
            setMessage('Por favor, introduce el nombre del amigo.');
            return;
        }

        try {
            const response = await fetch(`/api/v1/users/friends/${userName}`, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                    'Authorization': `Bearer ${jwt}`,
                },
            });

            if (response.ok) {
                setMessage(`Amigo ${userName} agregado exitosamente.`);
                setUserName(''); // Limpia el input

            } else {
                const errorData = await response.text();
                setMessage(`Error: ${errorData}`);
            }
        } catch (error) {
            setMessage('Error al conectar con el servidor.');
        }
    };


    const handleRemoveInvitation = async (invitationId) => {
        try {
            const response = await fetch(`/api/v1/users/friendsInvitation/${invitationId}`, {
                method: 'DELETE',
                headers: {
                    'Authorization': `Bearer ${jwt}`,
                },
            });

            if (response.ok) {
                setMessage('Invitacion eliminada exitosamente.');
                setInvitations((prevFriends) => prevFriends.filter((invitation) => invitation.id !== invitationId)); // Actualiza la lista
            } else {
                const errorData = await response.text();
                setMessage(`Error: ${errorData}`);
            }
        } catch (error) {
            setMessage('Error al conectar con el servidor.');
        }
    };


    // Función para eliminar un amigo
    const handleRemoveFriend = async (friendId) => {
        try {
            const response = await fetch(`/api/v1/users/friends/${friendId}`, {
                method: 'DELETE',
                headers: {
                    'Authorization': `Bearer ${jwt}`,
                },
            });

            if (response.ok) {
                setMessage('Amigo eliminado exitosamente.');
                setFriends((prevFriends) => prevFriends.filter((friend) => friend.id !== friendId)); // Actualiza la lista
            } else {
                const errorData = await response.text();
                setMessage(`Error: ${errorData}`);
            }
        } catch (error) {
            setMessage('Error al conectar con el servidor.');
        }
    };

    const handleAcceptFriend = async (invitation) => {
        try {
            const response = await fetch(`/api/v1/users/friendsInvitation/${invitation.id}`, {
                method: 'POST',
                headers: {
                    'Authorization': `Bearer ${jwt}`,
                },
            });

            if (response.ok) {
                setMessage('Amigo aceptado exitosamente.');
                setInvitations((prevFriends) => prevFriends.filter((inv) => inv.id !== invitation.id)); // Actualiza la lista
                setFriends((prevFriends) => [...prevFriends, invitation.sendUser]); // Actualiza la lista
            } else {
                const errorData = await response.text();
                setMessage(`Error: ${errorData}`);
            }
        } catch (error) {
            setMessage('Error al conectar con el servidor.');
        }
    };
 
    const handleAcceptMatchInvitation = async (invitation) => {
        try {
            // Realiza la solicitud al endpoint para unirse a la partida
           
            const response = await fetch(`/api/v1/users/matchInvitation/${invitation.id}`, {
                method: 'POST',
                headers: {
                    'Authorization': `Bearer ${jwt}`,
                    'Content-Type': 'application/json',
                },
            });
            
            if (response.ok) {
                // Si la solicitud es exitosa, redirige a la lista de jugadores
                navigate(`/matches/${invitation.match.id}/players`);
            } else {
                const errorData = await response.json();
                throw new Error(errorData.message || "Failed to join the match");
            }
        } catch (error) {
            setMessage(`Error: ${error.message || "Error al conectar con el servidor."}`);
        }
    };

    const handleRemoveMatchInvitation = async (invitationId) => {
        try {
            const response = await fetch(`/api/v1/users/matchInvitation/${invitationId}`, {
                method: 'DELETE',
                headers: {
                    'Authorization': `Bearer ${jwt}`,
                },
            });

            if (response.ok) {
                setMessage('Invitacion eliminada exitosamente.');
                setInvitations((prevFriends) => prevFriends.filter((invitation) => invitation.id !== invitationId)); // Actualiza la lista
            } else {
                const errorData = await response.text();
                setMessage(`Error: ${errorData}`);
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
                value={userName}
                onChange={(e) => setUserName(e.target.value)}
                style={{ width: '100%', padding: '10px', marginBottom: '10px' }}
            />
            <button
                onClick={handleAddInvitation}
                style={{
                    width: '100%',
                    padding: '10px',
                    backgroundColor: '#007BFF',
                    color: 'white',
                    border: 'none',
                    cursor: 'pointer',
                }}
            >
                Enviar solicitud de amistad
            </button>
            {message && <p style={{ marginTop: '10px', color: 'red' }}>{message}</p>}

            <h2>Lista de Amigos</h2>
            <ul style={{ padding: '10', listStyle: 'none' }}>
                {friends.length > 0 ? (
                    friends.map((friend) => (
                        <li
                            key={friend.id}
                            style={{
                                padding: '5px 0',
                                borderBottom: '1px solid #ccc',
                                display: 'flex',
                                justifyContent: 'space-between',
                                alignItems: 'center',
                            }}
                        >
                            {friend.username}
                            <button
                                onClick={() => handleRemoveFriend(friend.id)}
                                style={{
                                    backgroundColor: 'red',
                                    color: 'white',
                                    border: 'none',
                                    cursor: 'pointer',
                                    padding: '5px 10px',
                                }}
                            >
                                Eliminar
                            </button>
                        </li>
                    ))
                ) : (
                    <p>No tienes amigos en tu lista.</p>
                )}
            </ul>

            <h2>Solicitudes de Amistad</h2>
            <ul style={{ padding: '10', listStyle: 'none' }}>
                {invitations.length > 0 ? (
                    invitations.map((invitation) => (
                        <li
                            key={invitation.id}
                            style={{
                                padding: '5px 0',
                                borderBottom: '1px solid #ccc',
                                display: 'flex',
                                justifyContent: 'space-between',
                                alignItems: 'center',
                            }}
                        >
                            {invitation.sendUser.username}
                            <button
                                onClick={() => handleRemoveInvitation(invitation.id)}
                                style={{
                                    backgroundColor: 'red',
                                    color: 'white',
                                    border: 'none',
                                    cursor: 'pointer',
                                    padding: '5px 10px',
                                }}
                            >
                                Eliminar
                            </button>

                            <button
                                onClick={() => handleAcceptFriend(invitation)}
                                style={{
                                    backgroundColor: 'green',
                                    color: 'white',
                                    border: 'none',
                                    cursor: 'pointer',
                                    padding: '5px 10px',
                                }}
                            >
                                Aceptar
                            </button>
                        </li>
                    ))
                ) : (
                    <p>No tienes amigos en tu lista.</p>
                )}
            </ul>

            <div>
                <h2>Invitaciones de partida</h2>
                <ul style={{ padding: '10', listStyle: 'none' }}>
                    {matchInvitations.length > 0 ? (
                        matchInvitations.map((invitation) => (
                            <li
                                key={invitation.id}
                                style={{
                                    padding: '5px 0',
                                    borderBottom: '1px solid #ccc',
                                    display: 'flex',
                                    justifyContent: 'space-between',
                                    alignItems: 'center',
                                }}
                            >
                                {invitation.sendUser.username}
                                <button
                                    onClick={() => handleRemoveMatchInvitation(invitation.id)}
                                    style={{
                                        backgroundColor: 'red',
                                        color: 'white',
                                        border: 'none',
                                        cursor: 'pointer',
                                        padding: '5px 10px',
                                    }}
                                >
                                    Eliminar
                                </button>

                                <button
                                    onClick={() => handleAcceptMatchInvitation(invitation)}
                                    style={{
                                        backgroundColor: 'green',
                                        color: 'white',
                                        border: 'none',
                                        cursor: 'pointer',
                                        padding: '5px 10px',
                                    }}
                                >
                                    Aceptar
                                </button>
                            </li>
                        ))
                    ) : (
                        <p>No tienes amigos en tu lista.</p>
                    )}
                </ul>
            </div>
        </div>
    );
}
