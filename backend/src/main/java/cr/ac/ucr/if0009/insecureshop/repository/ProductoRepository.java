package cr.ac.ucr.if0009.insecureshop.repository;

import cr.ac.ucr.if0009.insecureshop.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
    Optional<Producto> findByCodigo(String codigo);
    List<Producto> findByCategoriaIgnoreCase(String categoria);
}
