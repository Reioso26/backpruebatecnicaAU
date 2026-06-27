package org.latacunga.dto;

import java.io.Serializable;

public class NivelCuentaDto implements Serializable {
    private Integer nivel;
    private Integer digitos;
    private Boolean usaSeparador;
    private String caracterSeparador;

    public NivelCuentaDto() {}

    public Integer getNivel() {
        return nivel;
    }

    public void setNivel(Integer nivel) {
        this.nivel = nivel;
    }

    public Integer getDigitos() {
        return digitos;
    }

    public void setDigitos(Integer digitos) {
        this.digitos = digitos;
    }

    public Boolean getUsaSeparador() {
        return usaSeparador;
    }

    public void setUsaSeparador(Boolean usaSeparador) {
        this.usaSeparador = usaSeparador;
    }

    public String getCaracterSeparador() {
        return caracterSeparador;
    }

    public void setCaracterSeparador(String caracterSeparador) {
        this.caracterSeparador = caracterSeparador;
    }

    @Override
    public String toString() {
        return "NivelCuentaDto{" +
                "nivel=" + nivel +
                ", digitos=" + digitos +
                ", usaSeparador=" + usaSeparador +
                ", caracterSeparador='" + caracterSeparador + '\'' +
                '}';
    }
}
