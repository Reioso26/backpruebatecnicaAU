package org.latacunga.repository;

import org.latacunga.entity.Catalogo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CatalogoRepository extends JpaRepository<Catalogo, Long> {
    List<Catalogo> findAllByEstado(String estado);
}
