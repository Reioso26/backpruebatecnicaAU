package org.latacunga.repository;

import org.latacunga.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
    List<Producto> findAllByEstado(String estado);

    boolean existsByCatalogoId(Long catalogoId);
}
