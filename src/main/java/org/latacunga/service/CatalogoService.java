package org.latacunga.service;

import org.latacunga.dto.CatalogoDto;
import org.latacunga.dto.commons.RespuestaWs;
import org.latacunga.entity.Catalogo;
import org.latacunga.mapper.CatalogoMapper;
import org.latacunga.repository.CatalogoRepository;
import org.latacunga.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class CatalogoService {

    @Autowired
    private CatalogoRepository catalogoRepository;

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private CatalogoMapper catalogoMapper;

    public List<Catalogo> consultaCatalogos() {
        try {
            return catalogoRepository.findAll();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    public RespuestaWs consultarCatalogosPorEstado(String estado) {
        try {
            List<Catalogo> catalogos = catalogoRepository.findAllByEstado(estado);
            return new RespuestaWs(Boolean.TRUE, catalogos.toString(), "CATALOGOS CONSULTADOS EXITOSAMENTE");
        } catch (Exception e) {
            return new RespuestaWs(Boolean.FALSE, null, "ERROR AL CONSULTAR CATALOGOS");
        }
    }

    public Catalogo obtenerPorId(Long id) {
        try {
            return catalogoRepository.findById(id).orElse(null);
        } catch (Exception e) {
            return null;
        }
    }

    public RespuestaWs guardar(CatalogoDto catalogoDto) {
        try {
            // Validaciones de datos obligatorios
            if (catalogoDto.getDescripcion() == null || catalogoDto.getDescripcion().trim().isEmpty()) {
                return new RespuestaWs(Boolean.FALSE, null, "La descripción del catálogo es obligatoria.");
            }
            if (catalogoDto.getEstado() == null || catalogoDto.getEstado().trim().isEmpty()) {
                return new RespuestaWs(Boolean.FALSE, null, "El estado del catálogo es obligatorio.");
            }

            // Creación limpia
            Catalogo catalogo = catalogoMapper.toEntity(catalogoDto);
            catalogo.setId(null);
            catalogo.setUsuarioCreacion(catalogoDto.getUsuarioCreacion() != null ? catalogoDto.getUsuarioCreacion() : "admin");
            catalogo.setFechaCreacion(new Date());
            catalogo.setUsuarioModificacion(null);
            catalogo.setFechaModificacion(null);

            Catalogo catalogoGuardado = catalogoRepository.save(catalogo);
            return new RespuestaWs(Boolean.TRUE, catalogoGuardado.getId().toString(), "REGISTRO EXITOSO");
        } catch (Exception e) {
            e.printStackTrace();
            return new RespuestaWs(Boolean.FALSE, null, e.getMessage());
        }
    }

    public RespuestaWs actualizar(CatalogoDto catalogoDto) {
        try {
            if (catalogoDto.getId() == null) {
                return new RespuestaWs(Boolean.FALSE, null, "El ID del catálogo es obligatorio para actualizar.");
            }
            if (catalogoDto.getDescripcion() == null || catalogoDto.getDescripcion().trim().isEmpty()) {
                return new RespuestaWs(Boolean.FALSE, null, "La descripción del catálogo es obligatoria.");
            }
            if (catalogoDto.getEstado() == null || catalogoDto.getEstado().trim().isEmpty()) {
                return new RespuestaWs(Boolean.FALSE, null, "El estado del catálogo es obligatorio.");
            }

            Optional<Catalogo> optional = catalogoRepository.findById(catalogoDto.getId());
            if (!optional.isPresent()) {
                return new RespuestaWs(Boolean.FALSE, null, "El catálogo con ID " + catalogoDto.getId() + " no existe.");
            }

            Catalogo catalogo = optional.get();
            catalogo.setDescripcion(catalogoDto.getDescripcion());
            catalogo.setEstado(catalogoDto.getEstado());
            catalogo.setUsuarioModificacion(catalogoDto.getUsuarioModificacion() != null ? catalogoDto.getUsuarioModificacion() : "admin");
            catalogo.setFechaModificacion(new Date());

            Catalogo catalogoGuardado = catalogoRepository.save(catalogo);
            return new RespuestaWs(Boolean.TRUE, catalogoGuardado.getId().toString(), "ACTUALIZACION EXITOSA");
        } catch (Exception e) {
            e.printStackTrace();
            return new RespuestaWs(Boolean.FALSE, null, e.getMessage());
        }
    }

    public RespuestaWs eliminar(Long id) {
        try {
            if (!catalogoRepository.existsById(id)) {
                return new RespuestaWs(Boolean.FALSE, null, "El catálogo con ID " + id + " no existe.");
            }
            // Validar integridad referencial (no se puede eliminar si tiene productos asociados)
            if (productoRepository.existsByCatalogoId(id)) {
                return new RespuestaWs(Boolean.FALSE, null, "No se puede eliminar el catálogo porque tiene productos asociados.");
            }
            catalogoRepository.deleteById(id);
            return new RespuestaWs(Boolean.TRUE, id.toString(), "ELIMINACION EXITOSA");
        } catch (Exception e) {
            return new RespuestaWs(Boolean.FALSE, null, "ERROR AL ELIMINAR: " + e.getMessage());
        }
    }
}
