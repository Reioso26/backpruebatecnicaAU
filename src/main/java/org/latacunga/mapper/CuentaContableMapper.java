package org.latacunga.mapper;

import org.latacunga.dto.CuentaContableDto;
import org.latacunga.entity.CuentaContable;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import java.util.List;

@Mapper(componentModel = "spring")
public interface CuentaContableMapper {

    @Mapping(source = "idNivel", target = "nivelCuenta.nivel")
    @Mapping(source = "idCuentaPadre", target = "cuentaPadre.idCuenta")
    CuentaContable toEntity(CuentaContableDto cuentaContableDto);

    @Mapping(source = "nivelCuenta.nivel", target = "idNivel")
    @Mapping(source = "cuentaPadre.idCuenta", target = "idCuentaPadre")
    CuentaContableDto toDto(CuentaContable cuentaContable);

    List<CuentaContable> toEntity(List<CuentaContableDto> cuentaContableDtos);
    List<CuentaContableDto> toDto(List<CuentaContable> cuentasContables);
}
