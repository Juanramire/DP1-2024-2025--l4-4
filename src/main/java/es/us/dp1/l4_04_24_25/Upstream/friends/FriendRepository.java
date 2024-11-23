package es.us.dp1.l4_04_24_25.Upstream.friends;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

public interface FriendRepository extends CrudRepository<Friend, Integer>{

    List<Friend> findAll();
    Friend findByName(String name);
    
}
