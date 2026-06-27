package org.latacunga.resource;

import org.latacunga.dto.ProductoDto;
import org.latacunga.dto.commons.SolicitudWs;
import org.latacunga.entity.Producto;
import org.latacunga.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/producto")
public class ProductoResource {

    @Autowired
    private ProductoService productoService;

    @PostMapping("/list")
    public ResponseEntity<?> consultaProductos() {
        try {
            return new ResponseEntity<>(productoService.consultaProductos(), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/list/estado")
    public ResponseEntity<?> consultaEstados(@RequestBody SolicitudWs solicitudWs) {
        try {
            return new ResponseEntity<>(productoService.consultarProductosPorEstado(solicitudWs.getEstado()),
                    HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/ver/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
        try {
            Producto producto = productoService.obtenerPorId(id);
            if (producto == null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(producto, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/guardar")
    public ResponseEntity<?> guardar(@RequestBody ProductoDto productoDto) {
        try {
            return new ResponseEntity<>(productoService.guardar(productoDto), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/actualizar")
    public ResponseEntity<?> actualizar(@RequestBody ProductoDto productoDto) {
        try {
            return new ResponseEntity<>(productoService.actualizar(productoDto), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        try {
            return new ResponseEntity<>(productoService.eliminar(id), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/reporte")
    public ResponseEntity<?> generarReporte() {
        try {
            byte[] pdfBytes = productoService.generarReporte();
            if (pdfBytes == null) {
                return new ResponseEntity<>("Error al generar el reporte", HttpStatus.INTERNAL_SERVER_ERROR);
            }
            return ResponseEntity.ok()
                    .header("Content-Disposition", "attachment; filename=reporte_productos.pdf")
                    .contentType(org.springframework.http.MediaType.APPLICATION_PDF)
                    .body(pdfBytes);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
