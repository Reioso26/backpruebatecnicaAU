package org.latacunga.repository;

import org.latacunga.entity.CuentaContable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;

@Repository
public interface CuentaContableRepository extends JpaRepository<CuentaContable, Long> {
    Optional<CuentaContable> findByCodigo(String codigo);
    List<CuentaContable> findAllByCuentaPadreIdCuenta(Long idCuentaPadre);
    List<CuentaContable> findAllByOrderByCodigoAsc();
}
