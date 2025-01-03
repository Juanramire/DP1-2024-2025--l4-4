package es.us.dp1.l4_04_24_25.Upstream.friends;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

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

    @Transactional(readOnly = true)
    public List<Friend> getAllFriends() {
        return friendRepository.findAll();
    }

    @Transactional(readOnly = true)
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
    public void addFriend(Integer userId, Integer friendId) {
        // Verifica que ambos usuarios existan
        User owner = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        User friend = userRepository.findById(friendId)
                .orElseThrow(() -> new IllegalArgumentException("Friend not found"));

        // Verifica que no se duplique la relación
        Optional<Friend> existingFriend = friendRepository.findByOwnerAndFriend(owner, friend);
        if (existingFriend.isPresent()) {
            throw new IllegalArgumentException("This friend is already added");
        }

        // Crea la relación de amistad
        Friend friendship = new Friend();
        friendship.setOwner(owner);
        friendship.setFriend(friend);

        // Guarda la relación
        friendRepository.save(friendship);
    }


    @Transactional
    public void delete(Integer id) {
        friendRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<User> getFriendsOfUser(Integer userId) {
        User owner = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        // Obtén las relaciones de amistad y mapea solo los usuarios amigos
        return friendRepository.findByOwner(owner).stream()
                .map(Friend::getFriend)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public Friend getFriendById(Integer id) {
        return friendRepository.findById(id).orElse(null);
    }
}
