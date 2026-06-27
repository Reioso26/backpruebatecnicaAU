package org.latacunga.resource;

import org.latacunga.dto.CuentaContableDto;
import org.latacunga.dto.commons.RespuestaWs;
import org.latacunga.entity.CuentaContable;
import org.latacunga.service.CuentaContableService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cuentacontable")
public class CuentaContableResource {

    @Autowired
    private CuentaContableService cuentaContableService;

    @PostMapping("/list")
    public ResponseEntity<?> consultaCuentas() {
        try {
            return new ResponseEntity<>(cuentaContableService.listarDto(), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/ver/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
        try {
            CuentaContable cc = cuentaContableService.obtenerPorId(id);
            if (cc == null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(cc, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/guardar")
    public ResponseEntity<?> guardar(@RequestBody CuentaContableDto dto) {
        try {
            return new ResponseEntity<>(cuentaContableService.guardar(dto), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/actualizar")
    public ResponseEntity<?> actualizar(@RequestBody CuentaContableDto dto) {
        try {
            return new ResponseEntity<>(cuentaContableService.actualizar(dto), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        try {
            return new ResponseEntity<>(cuentaContableService.eliminar(id), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/siguiente-secuencia")
    public ResponseEntity<?> obtenerSiguienteSecuenciaYCodigo(@RequestBody CuentaContableDto dto) {
        try {
            Integer seq = cuentaContableService.obtenerSiguienteSecuencia(dto.getIdNivel(), dto.getIdCuentaPadre());
            String cod = cuentaContableService.generarCodigoCuenta(dto.getIdNivel(), dto.getIdCuentaPadre(), seq);
            RespuestaWs respuesta = new RespuestaWs(Boolean.TRUE, seq + "|" + cod, "Secuencia calculada");
            return new ResponseEntity<>(respuesta, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
