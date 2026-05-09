package stefy.unibe.facturas.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import stefy.unibe.facturas.models.Facturas;
import java.util.List;

@Repository
public interface FacturaRepository extends JpaRepository<Facturas, Long> {
    List<Facturas> findByClienteNombreContainingIgnoreCase(String nombre);
}