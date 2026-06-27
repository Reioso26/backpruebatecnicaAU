package org.latacunga.mapper;

import org.latacunga.dto.NivelCuentaDto;
import org.latacunga.entity.NivelCuenta;
import org.mapstruct.Mapper;
import java.util.List;

@Mapper(componentModel = "spring")
public interface NivelCuentaMapper {
    NivelCuenta toEntity(NivelCuentaDto nivelCuentaDto);
    NivelCuentaDto toDto(NivelCuenta nivelCuenta);
    List<NivelCuenta> toEntity(List<NivelCuentaDto> nivelCuentaDtos);
    List<NivelCuentaDto> toDto(List<NivelCuenta> nivelesCuenta);
}
