package cl.duoc.inventario_oracle_api.repository;

import cl.duoc.inventario_oracle_api.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
}
