import { useState } from "react";
import tokenService from "../services/token.service";
import useFetchState from "../util/useFetchState";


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

    const handleSearchChange = (event) => {
        setSearchTerm(event.target.value);
    };

    const filteredFriends = friends.filter(friend =>
        friend.name.toLowerCase().includes(searchTerm.toLowerCase())
    );

    return (
        <div>
        <h1>Friends</h1>
        <input
            type="text"
            placeholder="Search for a friend"
            value={searchTerm}
            onChange={handleSearchChange}
        />
        <ul>
            {filteredFriends.map(friend => (
                <li key={friend.id}>{friend.name}</li>
            ))}
        </ul>
        <h2>All Users</h2>
        <ul>
            {friends.map(friend => (
                <li key={friend.id}>{friend.name}</li>
            ))}
        </ul>
    </div>
);
}