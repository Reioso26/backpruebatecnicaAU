package org.latacunga.resource;

import org.latacunga.dto.CatalogoDto;
import org.latacunga.dto.commons.SolicitudWs;
import org.latacunga.entity.Catalogo;
import org.latacunga.service.CatalogoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/catalogo")
public class CatalogoResource {

    @Autowired
    private CatalogoService catalogoService;

    @PostMapping("/list")
    public ResponseEntity<?> consultaCatalogos() {
        try {
            return new ResponseEntity<>(catalogoService.consultaCatalogos(), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/list/estado")
    public ResponseEntity<?> consultaEstados(@RequestBody SolicitudWs solicitudWs) {
        try {
            return new ResponseEntity<>(catalogoService.consultarCatalogosPorEstado(solicitudWs.getEstado()), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/ver/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
        try {
            Catalogo catalogo = catalogoService.obtenerPorId(id);
            if (catalogo == null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(catalogo, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/guardar")
    public ResponseEntity<?> guardar(@RequestBody CatalogoDto catalogoDto) {
        try {
            return new ResponseEntity<>(catalogoService.guardar(catalogoDto), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/actualizar")
    public ResponseEntity<?> actualizar(@RequestBody CatalogoDto catalogoDto) {
        try {
            return new ResponseEntity<>(catalogoService.actualizar(catalogoDto), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        try {
            return new ResponseEntity<>(catalogoService.eliminar(id), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
