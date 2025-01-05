package es.us.dp1.l4_04_24_25.Upstream.friends;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import es.us.dp1.l4_04_24_25.Upstream.user.User;
import es.us.dp1.l4_04_24_25.Upstream.user.UserRepository;

@Service
public class FriendService {

    @Autowired
    private UserRepository userRepository;

    public FriendService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Optional<User> findUserById(Integer userId) {
        return userRepository.findById(userId);
    }

    public User findUserByUsername(String username) {
        return userRepository.findByUsername(username).orElseThrow(() -> new IllegalArgumentException("User not found"));
    }

    public void addFriend(Integer userId, Integer friendId) {
        Optional<User> userOpt = userRepository.findById(userId);
        Optional<User> friendOpt = userRepository.findById(friendId);

        if (userOpt.isPresent() && friendOpt.isPresent()) {
            User user = userOpt.get();
            User friend = friendOpt.get();

            user.addFriend(friend); // Relación recíproca
            userRepository.save(user);
            userRepository.save(friend); // Guarda ambos en la base de datos
        } else {
            throw new IllegalArgumentException("Usuario o amigo no encontrado");
        }
    }

    public void removeFriend(Integer userId, Integer friendId) {
        Optional<User> userOpt = userRepository.findById(userId);
        Optional<User> friendOpt = userRepository.findById(friendId);

        if (userOpt.isPresent() && friendOpt.isPresent()) {
            User user = userOpt.get();
            User friend = friendOpt.get();

            user.removeFriend(friend); // Relación recíproca
            userRepository.save(user);
            userRepository.save(friend); // Guarda ambos en la base de datos
        } else {
            throw new IllegalArgumentException("Usuario o amigo no encontrado");
        }
    }

}
