package org.latacunga.dto.commons;

import java.io.Serializable;

public class RespuestaWs implements Serializable {
    private Long id;
    private String data;
    private String mensaje;
    private Boolean estado;

    public RespuestaWs() {}
    public RespuestaWs(Long id) {
        this.id = id;
    }
    public RespuestaWs(Boolean estado, String data, String mensaje) {
        this.estado = estado;
        this.data = data;
        this.mensaje = mensaje;
    }
    public RespuestaWs(Long id, String data, String mensaje, Boolean estado) {
        this.id = id;
        this.data = data;
        this.mensaje = mensaje;
        this.estado = estado;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "RespuestaWs{" +
                "id=" + id +
                ", data='" + data + '\'' +
                ", mensaje='" + mensaje + '\'' +
                ", estado=" + estado +
                '}';
    }
}
