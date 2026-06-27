package org.latacunga.resource;

import org.latacunga.dto.NivelCuentaDto;
import org.latacunga.entity.NivelCuenta;
import org.latacunga.service.NivelCuentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/nivelcuenta")
public class NivelCuentaResource {

    @Autowired
    private NivelCuentaService nivelCuentaService;

    @PostMapping("/list")
    public ResponseEntity<?> consultaNiveles() {
        try {
            return new ResponseEntity<>(nivelCuentaService.consultaNiveles(), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/ver/{nivel}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Integer nivel) {
        try {
            NivelCuenta nc = nivelCuentaService.obtenerPorId(nivel);
            if (nc == null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(nc, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/guardar")
    public ResponseEntity<?> guardar(@RequestBody NivelCuentaDto dto) {
        try {
            return new ResponseEntity<>(nivelCuentaService.guardar(dto), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/actualizar")
    public ResponseEntity<?> actualizar(@RequestBody NivelCuentaDto dto) {
        try {
            return new ResponseEntity<>(nivelCuentaService.actualizar(dto), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/eliminar/{nivel}")
    public ResponseEntity<?> eliminar(@PathVariable Integer nivel) {
        try {
            return new ResponseEntity<>(nivelCuentaService.eliminar(nivel), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
