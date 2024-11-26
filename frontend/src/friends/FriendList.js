import { useState } from "react";
import tokenService from "../services/token.service";
import useFetchState from "../util/useFetchState";
import axios from "axios";

export default function FriendList() {
    const [message, setMessage] = useState(null);
    const [visible, setVisible] = useState(false);
    const [friends, setFriends] = useFetchState(
        [],
        `/api/v1/friends`,
        tokenService.getLocalAccessToken(),
        setMessage,
        setVisible
    );

    const [searchTerm, setSearchTerm] = useState("");
    const [newFriendName, setNewFriendName] = useState("");

    const handleSearchChange = (event) => {
        setSearchTerm(event.target.value);
    };

    const handleNewFriendChange = (event) => {
        setNewFriendName(event.target.value);
    };

    const handleAddFriend = async (event) => {
        event.preventDefault();
        try {
            const response = await axios.post(
                "/api/v1/friends/add",
                { name: newFriendName },
                {
                    headers: {
                        Authorization: `Bearer ${tokenService.getLocalAccessToken()}`,
                    },
                }
            );
            setMessage(response.data);
            setVisible(true);
            setNewFriendName("");
            // Optionally, refresh the friend list
            setFriends([...friends, { name: newFriendName }]);
        } catch (error) {
            const errorMessage = error.response?.data?.message || "Error adding friend";
            setMessage(errorMessage);
            setVisible(true);
        }
    };

    const filteredFriends = friends.filter(friend =>
        friend.name.toLowerCase().includes(searchTerm.toLowerCase())
    );

    return (
        <div>
            <h2>Add a New Friend</h2>
            <form onSubmit={handleAddFriend}>
                <input
                    type="text"
                    placeholder="Friend's name"
                    value={newFriendName}
                    onChange={handleNewFriendChange}
                />
                <button type="submit">Add Friend</button>
            </form>
            {visible && <p>{message}</p>}
            <h2>Friends</h2>
            <ul>
                {friends.map(friend => (
                    <li key={friend.id}>{friend.name}</li>
                ))}
            </ul>
        </div>
    );
}