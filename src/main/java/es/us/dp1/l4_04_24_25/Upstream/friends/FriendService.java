package es.us.dp1.l4_04_24_25.Upstream.friends;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class FriendService {

    private final FriendRepository friendRepository;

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

    @Transactional
    public Friend save (Friend friend) {
        return friendRepository.save(friend);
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
