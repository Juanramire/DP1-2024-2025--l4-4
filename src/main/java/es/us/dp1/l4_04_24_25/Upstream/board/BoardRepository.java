package es.us.dp1.l4_04_24_25.Upstream.board;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

public interface BoardRepository extends CrudRepository<Board, Integer> {
    List<Board> findAll();
}
