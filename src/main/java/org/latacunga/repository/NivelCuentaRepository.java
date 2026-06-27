package org.latacunga.repository;

import org.latacunga.entity.NivelCuenta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NivelCuentaRepository extends JpaRepository<NivelCuenta, Integer> {
}
