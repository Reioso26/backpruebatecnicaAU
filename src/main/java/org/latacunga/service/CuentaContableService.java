package org.latacunga.service;

import org.latacunga.dto.CuentaContableDto;
import org.latacunga.dto.commons.RespuestaWs;
import org.latacunga.entity.CuentaContable;
import org.latacunga.entity.NivelCuenta;
import org.latacunga.mapper.CuentaContableMapper;
import org.latacunga.repository.CuentaContableRepository;
import org.latacunga.repository.NivelCuentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CuentaContableService {

    @Autowired
    private CuentaContableRepository cuentaContableRepository;

    @Autowired
    private NivelCuentaRepository nivelCuentaRepository;

    @Autowired
    private CuentaContableMapper cuentaContableMapper;

    public List<CuentaContable> consultaCuentas() {
        try {
            return cuentaContableRepository.findAllByOrderByCodigoAsc();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    public List<CuentaContableDto> listarDto() {
        try {
            return cuentaContableMapper.toDto(consultaCuentas());
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    public CuentaContable obtenerPorId(Long idCuenta) {
        try {
            return cuentaContableRepository.findById(idCuenta).orElse(null);
        } catch (Exception e) {
            return null;
        }
    }

    public RespuestaWs guardar(CuentaContableDto dto) {
        try {
            if (dto.getCodigo() == null || dto.getCodigo().trim().isEmpty()) {
                return new RespuestaWs(Boolean.FALSE, null, "El código es obligatorio.");
            }
            if (dto.getDescripcion() == null || dto.getDescripcion().trim().isEmpty()) {
                return new RespuestaWs(Boolean.FALSE, null, "La descripción es obligatoria.");
            }
            dto.setDescripcion(dto.getDescripcion().trim().toUpperCase());
            if (dto.getIdNivel() == null) {
                return new RespuestaWs(Boolean.FALSE, null, "El nivel es obligatorio.");
            }
            // Validar nivel
            Optional<NivelCuenta> nivelOpt = nivelCuentaRepository.findById(dto.getIdNivel());
            if (!nivelOpt.isPresent()) {
                return new RespuestaWs(Boolean.FALSE, null, "El nivel " + dto.getIdNivel() + " no existe.");
            }

            // Validar cuenta padre
            CuentaContable padre = null;
            if (dto.getIdCuentaPadre() != null) {
                Optional<CuentaContable> padreOpt = cuentaContableRepository.findById(dto.getIdCuentaPadre());
                if (!padreOpt.isPresent()) {
                    return new RespuestaWs(Boolean.FALSE, null, "La cuenta padre especificada no existe.");
                }
                padre = padreOpt.get();
            }

            // Validar duplicado de código
            Optional<CuentaContable> dupCodigo = cuentaContableRepository.findByCodigo(dto.getCodigo());
            if (dupCodigo.isPresent()) {
                return new RespuestaWs(Boolean.FALSE, null,
                        "El código de cuenta '" + dto.getCodigo() + "' ya está registrado.");
            }

            CuentaContable entity = cuentaContableMapper.toEntity(dto);
            entity.setIdCuenta(null); // Asegurar creación
            entity.setNivelCuenta(nivelOpt.get());
            entity.setCuentaPadre(padre);
            entity.setTipo("M"); // Por defecto es Movimiento, se recalcula de inmediato
            if (entity.getDebitos() == null)
                entity.setDebitos(java.math.BigDecimal.ZERO);
            if (entity.getCreditos() == null)
                entity.setCreditos(java.math.BigDecimal.ZERO);

            CuentaContable guardado = cuentaContableRepository.save(entity);
            actualizarTiposCuentas();
            return new RespuestaWs(Boolean.TRUE, guardado.getIdCuenta().toString(), "REGISTRO EXITOSO");
        } catch (Exception e) {
            return new RespuestaWs(Boolean.FALSE, null, e.getMessage());
        }
    }

    public RespuestaWs actualizar(CuentaContableDto dto) {
        try {
            System.out.println("=== UPDATE REQUEST === ID: " + dto.getIdCuenta() + ", Desc: " + dto.getDescripcion() + ", Codigo: " + dto.getCodigo() + ", Nivel: " + dto.getIdNivel() + ", Padre: " + dto.getIdCuentaPadre());
            if (dto.getIdCuenta() == null) {
                return new RespuestaWs(Boolean.FALSE, null, "El ID de la cuenta es obligatorio para actualizar.");
            }
            if (dto.getCodigo() == null || dto.getCodigo().trim().isEmpty()) {
                return new RespuestaWs(Boolean.FALSE, null, "El código es obligatorio.");
            }
            if (dto.getDescripcion() == null || dto.getDescripcion().trim().isEmpty()) {
                return new RespuestaWs(Boolean.FALSE, null, "La descripción es obligatoria.");
            }
            dto.setDescripcion(dto.getDescripcion().trim().toUpperCase());
            if (dto.getIdNivel() == null) {
                return new RespuestaWs(Boolean.FALSE, null, "El nivel es obligatorio.");
            }
            Optional<CuentaContable> existenteOpt = cuentaContableRepository.findById(dto.getIdCuenta());
            if (!existenteOpt.isPresent()) {
                return new RespuestaWs(Boolean.FALSE, null,
                        "La cuenta contable con ID " + dto.getIdCuenta() + " no existe.");
            }

            // Validar nivel
            Optional<NivelCuenta> nivelOpt = nivelCuentaRepository.findById(dto.getIdNivel());
            if (!nivelOpt.isPresent()) {
                return new RespuestaWs(Boolean.FALSE, null, "El nivel " + dto.getIdNivel() + " no existe.");
            }

            // Validar cuenta padre
            CuentaContable padre = null;
            if (dto.getIdCuentaPadre() != null) {
                if (dto.getIdCuentaPadre().equals(dto.getIdCuenta())) {
                    return new RespuestaWs(Boolean.FALSE, null, "Una cuenta no puede ser padre de sí misma.");
                }
                Optional<CuentaContable> padreOpt = cuentaContableRepository.findById(dto.getIdCuentaPadre());
                if (!padreOpt.isPresent()) {
                    return new RespuestaWs(Boolean.FALSE, null, "La cuenta padre especificada no existe.");
                }
                padre = padreOpt.get();
            }

            // Validar duplicado de código para otra cuenta
            Optional<CuentaContable> dupCodigo = cuentaContableRepository.findByCodigo(dto.getCodigo());
            if (dupCodigo.isPresent() && !dupCodigo.get().getIdCuenta().equals(dto.getIdCuenta())) {
                return new RespuestaWs(Boolean.FALSE, null,
                        "El código de cuenta '" + dto.getCodigo() + "' ya está registrado en otra cuenta.");
            }

            CuentaContable entity = existenteOpt.get();
            entity.setCodigo(dto.getCodigo());
            entity.setDescripcion(dto.getDescripcion().trim().toUpperCase());
            entity.setNivelCuenta(nivelOpt.get());
            entity.setCuentaPadre(padre);
            entity.setDebitos(dto.getDebitos() != null ? dto.getDebitos() : java.math.BigDecimal.ZERO);
            entity.setCreditos(dto.getCreditos() != null ? dto.getCreditos() : java.math.BigDecimal.ZERO);

            cuentaContableRepository.save(entity);
            actualizarTiposCuentas();
            return new RespuestaWs(Boolean.TRUE, dto.getIdCuenta().toString(), "ACTUALIZACION EXITOSA");
        } catch (Exception e) {
            return new RespuestaWs(Boolean.FALSE, null, e.getMessage());
        }
    }

    public RespuestaWs eliminar(Long idCuenta) {
        try {
            Optional<CuentaContable> existente = cuentaContableRepository.findById(idCuenta);
            if (!existente.isPresent()) {
                return new RespuestaWs(Boolean.FALSE, null, "La cuenta con ID " + idCuenta + " no existe.");
            }
            // Validar si tiene hijos
            List<CuentaContable> hijos = cuentaContableRepository.findAllByCuentaPadreIdCuenta(idCuenta);
            if (!hijos.isEmpty()) {
                return new RespuestaWs(Boolean.FALSE, null,
                        "No se puede eliminar la cuenta porque contiene subcuentas/cuentas hijas.");
            }
            cuentaContableRepository.deleteById(idCuenta);
            actualizarTiposCuentas();
            return new RespuestaWs(Boolean.TRUE, idCuenta.toString(), "ELIMINACION EXITOSA");
        } catch (Exception e) {
            return new RespuestaWs(Boolean.FALSE, null,
                    "No se puede eliminar la cuenta contable. Posiblemente está en uso.");
        }
    }

    public void actualizarTiposCuentas() {
        List<CuentaContable> todas = cuentaContableRepository.findAll();
        for (CuentaContable c : todas) {
            List<CuentaContable> hijas = cuentaContableRepository.findAllByCuentaPadreIdCuenta(c.getIdCuenta());
            String nuevoTipo = hijas.isEmpty() ? "M" : "A";
            if (!nuevoTipo.equals(c.getTipo())) {
                c.setTipo(nuevoTipo);
                cuentaContableRepository.save(c);
            }
        }
    }

    public Integer obtenerSiguienteSecuencia(Integer nivel, Long idCuentaPadre) {
        try {
            NivelCuenta nivelCuenta = nivelCuentaRepository.findById(nivel).orElse(null);
            if (nivelCuenta == null) {
                return 1;
            }

            List<CuentaContable> cuentas;
            if (idCuentaPadre == null) {
                cuentas = cuentaContableRepository.findAllByCuentaPadreIdCuenta(null);
            } else {
                cuentas = cuentaContableRepository.findAllByCuentaPadreIdCuenta(idCuentaPadre);
            }

            int maxSeq = 0;
            String parentPrefix = "";
            if (idCuentaPadre != null) {
                CuentaContable padre = cuentaContableRepository.findById(idCuentaPadre).orElse(null);
                if (padre != null) {
                    parentPrefix = padre.getCodigo();
                    if (nivelCuenta.getUsaSeparador() && nivelCuenta.getCaracterSeparador() != null) {
                        parentPrefix += nivelCuenta.getCaracterSeparador();
                    }
                }
            }

            for (CuentaContable c : cuentas) {
                String code = c.getCodigo();
                if (code.startsWith(parentPrefix)) {
                    String seqStr = code.substring(parentPrefix.length());
                    try {
                        int seq = Integer.parseInt(seqStr);
                        if (seq > maxSeq) {
                            maxSeq = seq;
                        }
                    } catch (NumberFormatException e) {
                        // ignore
                    }
                }
            }
            return maxSeq + 1;
        } catch (Exception e) {
            return 1;
        }
    }

    public String generarCodigoCuenta(Integer nivel, Long idCuentaPadre, Integer secuencia) {
        try {
            NivelCuenta nivelCuenta = nivelCuentaRepository.findById(nivel).orElse(null);
            if (nivelCuenta == null) {
                return "";
            }

            String parentPrefix = "";
            if (idCuentaPadre != null) {
                CuentaContable padre = cuentaContableRepository.findById(idCuentaPadre).orElse(null);
                if (padre != null) {
                    parentPrefix = padre.getCodigo();
                    if (nivelCuenta.getUsaSeparador() && nivelCuenta.getCaracterSeparador() != null) {
                        parentPrefix += nivelCuenta.getCaracterSeparador();
                    }
                }
            }

            String seqStr = String.format("%0" + nivelCuenta.getDigitos() + "d", secuencia);
            return parentPrefix + seqStr;
        } catch (Exception e) {
            return "";
        }
    }
}
