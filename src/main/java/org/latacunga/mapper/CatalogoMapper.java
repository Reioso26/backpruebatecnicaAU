package org.latacunga.mapper;

import org.latacunga.dto.CatalogoDto;
import org.latacunga.entity.Catalogo;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CatalogoMapper {
    Catalogo toEntity(CatalogoDto catalogoDto);
    CatalogoDto toDto(Catalogo catalogo);

    List<Catalogo> toEntity(List<CatalogoDto> catalogoDtos);
    List<CatalogoDto> toDto(List<Catalogo> catalogos);
}
