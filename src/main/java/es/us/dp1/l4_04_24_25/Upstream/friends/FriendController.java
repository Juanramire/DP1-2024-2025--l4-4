package es.us.dp1.l4_04_24_25.Upstream.friends;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import es.us.dp1.l4_04_24_25.Upstream.user.User;

@RestController
@RequestMapping("/api/v1/friends")
public class FriendController {

    @Autowired
    private FriendService friendService;

    @PostMapping("/{userId}/add/{friendId}")
    public ResponseEntity<String> addFriend(@PathVariable Integer userId, @PathVariable Integer friendId) {
        try {
            friendService.addFriend(userId, friendId);
            return ResponseEntity.ok("Friend added successfully");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    public FriendController(FriendService friendService) {
        this.friendService = friendService;
    }

    @GetMapping
    public List<Friend> getAllFriends() {
        return friendService.getAllFriends();
    }

    @GetMapping("/{userId}/friends")
    public List<User> getFriendsOfUser(@PathVariable Integer userId) {
        return friendService.getFriendsOfUser(userId);
    }

    @GetMapping("/{id})")
    public Friend getFriendById(Integer id) {
        return friendService.getFriendById(id);
    }
}
