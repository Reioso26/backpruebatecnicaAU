package org.latacunga.service;

import org.latacunga.dto.ProductoDto;
import org.latacunga.dto.DatosReporte;
import org.latacunga.dto.commons.RespuestaWs;
import org.latacunga.entity.Catalogo;
import org.latacunga.entity.Producto;
import org.latacunga.mapper.ProductoMapper;
import org.latacunga.repository.CatalogoRepository;
import org.latacunga.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import javax.sql.DataSource;
import java.io.InputStream;
import java.sql.Connection;
import java.util.HashMap;
import java.util.Map;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;

@Service
public class ProductoService {

    private static final Logger log = LoggerFactory.getLogger(ProductoService.class);

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private CatalogoRepository catalogoRepository;

    @Autowired
    private ProductoMapper productoMapper;

    @Autowired
    private DataSource dataSource;

    public List<Producto> consultaProductos() {
        try {
            return productoRepository.findAll();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    public RespuestaWs consultarProductosPorEstado(String estado) {
        try {
            List<Producto> productos = productoRepository.findAllByEstado(estado);
            return new RespuestaWs(Boolean.TRUE, productos.toString(), "PRODUCTOS CONSULTADOS EXITOSAMENTE");
        } catch (Exception e) {
            return new RespuestaWs(Boolean.FALSE, null, "ERROR AL CONSULTAR PRODUCTOS");
        }
    }

    public Producto obtenerPorId(Long id) {
        try {
            return productoRepository.findById(id).orElse(null);
        } catch (Exception e) {
            return null;
        }
    }

    public RespuestaWs guardar(ProductoDto productoDto) {
        try {
            // Validaciones de datos obligatorios
            if (productoDto.getNombre() == null || productoDto.getNombre().trim().isEmpty()) {
                return new RespuestaWs(Boolean.FALSE, null, "El nombre del producto es obligatorio.");
            }
            if (productoDto.getEstado() == null || productoDto.getEstado().trim().isEmpty()) {
                return new RespuestaWs(Boolean.FALSE, null, "El estado del producto es obligatorio.");
            }
            if (productoDto.getPrecio() == null) {
                return new RespuestaWs(Boolean.FALSE, null, "El precio del producto es obligatorio.");
            }
            if (productoDto.getStock() == null) {
                return new RespuestaWs(Boolean.FALSE, null, "El stock del producto es obligatorio.");
            }
            if (productoDto.getIdCatalogo() == null) {
                return new RespuestaWs(Boolean.FALSE, null, "El catálogo asociado es obligatorio.");
            }

            // Validar integridad referencial del catálogo
            Optional<Catalogo> catalogoOpt = catalogoRepository.findById(productoDto.getIdCatalogo());
            if (!catalogoOpt.isPresent()) {
                return new RespuestaWs(Boolean.FALSE, null, "El catálogo con ID " + productoDto.getIdCatalogo()
                        + " no existe. Integridad referencial inválida.");
            }

            // Creación limpia
            Producto producto = productoMapper.toEntity(productoDto);
            producto.setId(null);
            producto.setCatalogo(catalogoOpt.get());
            producto.setUsuarioCreacion(
                    productoDto.getUsuarioCreacion() != null ? productoDto.getUsuarioCreacion() : "admin");
            producto.setFechaCreacion(new Date());
            producto.setUsuarioModificacion(null);
            producto.setFechaModificacion(null);

            Producto productoGuardado = productoRepository.save(producto);
            return new RespuestaWs(Boolean.TRUE, productoGuardado.getId().toString(), "REGISTRO EXITOSO");
        } catch (Exception e) {
            e.printStackTrace();
            return new RespuestaWs(Boolean.FALSE, null, e.getMessage());
        }
    }

    public RespuestaWs actualizar(ProductoDto productoDto) {
        try {
            if (productoDto.getId() == null) {
                return new RespuestaWs(Boolean.FALSE, null, "El ID del producto es obligatorio para actualizar.");
            }
            if (productoDto.getNombre() == null || productoDto.getNombre().trim().isEmpty()) {
                return new RespuestaWs(Boolean.FALSE, null, "El nombre del producto es obligatorio.");
            }
            if (productoDto.getEstado() == null || productoDto.getEstado().trim().isEmpty()) {
                return new RespuestaWs(Boolean.FALSE, null, "El estado del producto es obligatorio.");
            }
            if (productoDto.getPrecio() == null) {
                return new RespuestaWs(Boolean.FALSE, null, "El precio del producto es obligatorio.");
            }
            if (productoDto.getStock() == null) {
                return new RespuestaWs(Boolean.FALSE, null, "El stock del producto es obligatorio.");
            }
            if (productoDto.getIdCatalogo() == null) {
                return new RespuestaWs(Boolean.FALSE, null, "El catálogo asociado es obligatorio.");
            }

            // Validar integridad referencial del catálogo
            Optional<Catalogo> catalogoOpt = catalogoRepository.findById(productoDto.getIdCatalogo());
            if (!catalogoOpt.isPresent()) {
                return new RespuestaWs(Boolean.FALSE, null, "El catálogo con ID " + productoDto.getIdCatalogo()
                        + " no existe. Integridad referencial inválida.");
            }

            Optional<Producto> optional = productoRepository.findById(productoDto.getId());
            if (!optional.isPresent()) {
                return new RespuestaWs(Boolean.FALSE, null,
                        "El producto con ID " + productoDto.getId() + " no existe.");
            }

            Producto producto = optional.get();
            producto.setNombre(productoDto.getNombre());
            producto.setDescripcion(productoDto.getDescripcion());
            producto.setPrecio(productoDto.getPrecio());
            producto.setTipoMedida(productoDto.getTipoMedida());
            producto.setStock(productoDto.getStock());
            producto.setEstado(productoDto.getEstado());
            producto.setCatalogo(catalogoOpt.get());
            producto.setUsuarioModificacion(
                    productoDto.getUsuarioModificacion() != null ? productoDto.getUsuarioModificacion() : "admin");
            producto.setFechaModificacion(new Date());

            Producto productoGuardado = productoRepository.save(producto);
            return new RespuestaWs(Boolean.TRUE, productoGuardado.getId().toString(), "ACTUALIZACION EXITOSA");
        } catch (Exception e) {
            e.printStackTrace();
            return new RespuestaWs(Boolean.FALSE, null, e.getMessage());
        }
    }

    public RespuestaWs eliminar(Long id) {
        try {
            if (!productoRepository.existsById(id)) {
                return new RespuestaWs(Boolean.FALSE, null, "El producto con ID " + id + " no existe.");
            }
            productoRepository.deleteById(id);
            return new RespuestaWs(Boolean.TRUE, id.toString(), "ELIMINACION EXITOSA");
        } catch (Exception e) {
            return new RespuestaWs(Boolean.FALSE, null, "ERROR AL ELIMINAR: " + e.getMessage());
        }
    }

    public byte[] generarReporte() {
        try (Connection conn = dataSource.getConnection()) {
            InputStream reportStream = new org.springframework.core.io.ClassPathResource(
                    "Reportes/Capacitacion/Capacitacion.jrxml").getInputStream();
            JasperReport jasperReport = JasperCompileManager.compileReport(reportStream);
            Map<String, Object> parameters = new HashMap<>();
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, conn);
            return JasperExportManager.exportReportToPdf(jasperPrint);
        } catch (Exception e) {
            log.error("Error al generar el reporte de productos con Jasper", e);
            return null;
        }
    }

    public byte[] generarReporte(DatosReporte datosReporte) {
        try (Connection conn = dataSource.getConnection()) {
            String jrxmlPath = "Reportes/Capacitacion/Capacitacion.jrxml";
            InputStream reportStream = new org.springframework.core.io.ClassPathResource(jrxmlPath).getInputStream();
            JasperReport jasperReport = JasperCompileManager.compileReport(reportStream);
            
            Map<String, Object> parameters = datosReporte.getParametros();
            if (parameters == null) {
                parameters = new HashMap<>();
            }
            
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, conn);
            return JasperExportManager.exportReportToPdf(jasperPrint);
        } catch (Exception e) {
            log.error("Error al generar el reporte de productos con Jasper y DatosReporte", e);
            return null;
        }
    }
}
