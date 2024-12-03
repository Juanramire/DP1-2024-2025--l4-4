package es.us.dp1.l4_04_24_25.Upstream.salmon;

import java.util.List;
import java.util.Optional;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface SalmonRepository extends CrudRepository<Salmon, Integer> {
        List<Salmon> findAll();

        Optional<Salmon> getSalmonById(Integer id);

    
}
