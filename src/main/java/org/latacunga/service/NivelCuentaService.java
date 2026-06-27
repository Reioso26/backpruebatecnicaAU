package org.latacunga.service;

import org.latacunga.dto.NivelCuentaDto;
import org.latacunga.dto.commons.RespuestaWs;
import org.latacunga.entity.NivelCuenta;
import org.latacunga.mapper.NivelCuentaMapper;
import org.latacunga.repository.NivelCuentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class NivelCuentaService {

    @Autowired
    private NivelCuentaRepository nivelCuentaRepository;

    @Autowired
    private NivelCuentaMapper nivelCuentaMapper;

    public List<NivelCuenta> consultaNiveles() {
        try {
            return nivelCuentaRepository.findAll();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    public NivelCuenta obtenerPorId(Integer nivel) {
        try {
            return nivelCuentaRepository.findById(nivel).orElse(null);
        } catch (Exception e) {
            return null;
        }
    }

    public RespuestaWs guardar(NivelCuentaDto dto) {
        try {
            if (dto.getNivel() == null) {
                return new RespuestaWs(Boolean.FALSE, null, "El nivel es obligatorio.");
            }
            if (dto.getDigitos() == null) {
                return new RespuestaWs(Boolean.FALSE, null, "La cantidad de dígitos es obligatoria.");
            }
            if (dto.getUsaSeparador() == null) {
                return new RespuestaWs(Boolean.FALSE, null, "Debe especificar si usa separador.");
            }

            Optional<NivelCuenta> existente = nivelCuentaRepository.findById(dto.getNivel());
            if (existente.isPresent()) {
                return new RespuestaWs(Boolean.FALSE, null, "El nivel " + dto.getNivel() + " ya está registrado.");
            }

            NivelCuenta entity = nivelCuentaMapper.toEntity(dto);
            nivelCuentaRepository.save(entity);
            return new RespuestaWs(Boolean.TRUE, dto.getNivel().toString(), "REGISTRO EXITOSO");
        } catch (Exception e) {
            return new RespuestaWs(Boolean.FALSE, null, e.getMessage());
        }
    }

    public RespuestaWs actualizar(NivelCuentaDto dto) {
        try {
            if (dto.getNivel() == null) {
                return new RespuestaWs(Boolean.FALSE, null, "El nivel es obligatorio para actualizar.");
            }
            if (dto.getDigitos() == null) {
                return new RespuestaWs(Boolean.FALSE, null, "La cantidad de dígitos es obligatoria.");
            }
            if (dto.getUsaSeparador() == null) {
                return new RespuestaWs(Boolean.FALSE, null, "Debe especificar si usa separador.");
            }

            Optional<NivelCuenta> existente = nivelCuentaRepository.findById(dto.getNivel());
            if (!existente.isPresent()) {
                return new RespuestaWs(Boolean.FALSE, null, "El nivel con ID " + dto.getNivel() + " no existe.");
            }

            NivelCuenta entity = nivelCuentaMapper.toEntity(dto);
            nivelCuentaRepository.save(entity);
            return new RespuestaWs(Boolean.TRUE, dto.getNivel().toString(), "ACTUALIZACION EXITOSA");
        } catch (Exception e) {
            return new RespuestaWs(Boolean.FALSE, null, e.getMessage());
        }
    }

    public RespuestaWs eliminar(Integer nivel) {
        try {
            Optional<NivelCuenta> existente = nivelCuentaRepository.findById(nivel);
            if (!existente.isPresent()) {
                return new RespuestaWs(Boolean.FALSE, null, "El nivel con ID " + nivel + " no existe.");
            }
            nivelCuentaRepository.deleteById(nivel);
            return new RespuestaWs(Boolean.TRUE, nivel.toString(), "ELIMINACION EXITOSA");
        } catch (Exception e) {
            return new RespuestaWs(Boolean.FALSE, null, "No se puede eliminar el nivel. Posiblemente está en uso.");
        }
    }
}
