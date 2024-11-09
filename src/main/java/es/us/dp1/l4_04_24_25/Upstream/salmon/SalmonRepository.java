package es.us.dp1.l4_04_24_25.Upstream.salmon;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SalmonRepository extends JpaRepository<Salmon, Long> {
    // Puedes añadir métodos personalizados si es necesario. Ejemplo:
    // List<Salmon> findByPair(boolean pair);
}
