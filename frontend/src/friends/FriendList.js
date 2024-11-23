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

    return (
        <div>
            <h1>Friends</h1>
        </div>
    );
}