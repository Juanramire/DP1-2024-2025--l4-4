package es.us.dp1.l4_04_24_25.Upstream.friends;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import es.us.dp1.l4_04_24_25.Upstream.user.User;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/api/users")
@SecurityRequirement(name = "bearerAuth")
public class FriendController {

    @Autowired
    private FriendService friendService;

    @PostMapping("/{userId}/friends/{friendName}")
    public ResponseEntity<?> addFriendByName(@PathVariable Integer userId, @PathVariable String friendName) {
        try {
            User friend = friendService.findUserByUsername(friendName);
            if (friend == null) {
                return ResponseEntity.badRequest().body("Usuario no encontrado.");
            }
            friendService.addFriend(userId, friend.getId());
            return ResponseEntity.ok("Amigo agregado exitosamente.");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{userId}/friends/{friendId}")
    public ResponseEntity<?> removeFriend(@PathVariable Integer userId, @PathVariable Integer friendId) {
        try {
            friendService.removeFriend(userId, friendId);
            return ResponseEntity.ok("Amigo eliminado exitosamente.");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/{userId}/friends")
    public ResponseEntity<List<User>> getFriends(@PathVariable Integer userId) {
        Optional<User> userOpt = friendService.findUserById(userId);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            List<User> friends = new ArrayList<>(user.getFriends()); // Convierte el Set a List
            return ResponseEntity.ok(friends);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
