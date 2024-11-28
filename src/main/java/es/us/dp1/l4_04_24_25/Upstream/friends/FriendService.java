package es.us.dp1.l4_04_24_25.Upstream.friends;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.us.dp1.l4_04_24_25.Upstream.user.User;
import es.us.dp1.l4_04_24_25.Upstream.user.UserRepository;

@Service
public class FriendService {

    @Autowired
    private FriendRepository friendRepository;
    @Autowired
    private UserRepository userRepository; 

    public FriendService(FriendRepository friendRepository) {
        this.friendRepository = friendRepository;
    }

    @Transactional (readOnly = true)
    public List<Friend> getAllFriends() {
        return friendRepository.findAll();
    }
    @Transactional (readOnly = true)
    public Friend findFriendByName(String name) {
        return friendRepository.findByName(name);
    }   
      
    public List<Friend> searchFriends(String name) {
        List<Friend> friendsList = new ArrayList<>();
        for (Friend friend : friendRepository.findAll()) {
            if (friend.getName().contains(name)) {
                friendsList.add(friend);
            }
        }
        return friendsList;
    }

    public void addFriend(Friend friend) {
        Optional<User> user = userRepository.findByUsername(friend.getName());
        if (user.isPresent()) {
            friendRepository.save(friend);
        } else {
            throw new IllegalArgumentException("User does not exist");
        }
    }

    @Transactional
    public void delete (Integer id) {
        friendRepository.deleteById(id);
    }

    @Transactional (readOnly = true)
    public Friend getFriendById(Integer id) {
        return friendRepository.findById(id).orElse(null);
    }
    
    
    
}
