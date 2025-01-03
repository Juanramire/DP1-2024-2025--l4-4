package es.us.dp1.l4_04_24_25.Upstream.friends;

import java.util.List;
import java.util.Optional;

import org.springframework.data.repository.CrudRepository;

import es.us.dp1.l4_04_24_25.Upstream.user.User;

public interface FriendRepository extends CrudRepository<Friend, Integer> {

    List<Friend> findAll();

    List<Friend> findByOwner(User owner); // Lista de amigos de un usuario

    Optional<Friend> findByOwnerAndFriend(User owner, User friend); // Verifica amistad

    Friend findByName(String name);

}
