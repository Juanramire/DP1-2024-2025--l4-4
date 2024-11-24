package es.us.dp1.l4_04_24_25.Upstream.friends;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/friends")
public class FriendController {

    private FriendService friendService;

    public FriendController(FriendService friendService) {
        this.friendService = friendService;
    }

    @GetMapping
    public List<Friend> getAllFriends() {
        return friendService.getAllFriends();
    }

    @GetMapping("/{id})")
    public Friend getFriendById(Integer id) {
        return friendService.getFriendById(id);
    }   

    @PostMapping
    public Friend create(Friend friend) {
        return friendService.save(friend);
    }
    

}
