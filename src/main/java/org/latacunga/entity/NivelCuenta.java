package org.latacunga.entity;

import org.latacunga.util.EsquemaConfig;
import javax.persistence.*;

@Entity
@Table(name = "niveles_cuenta", schema = EsquemaConfig.capacitacion)
public class NivelCuenta {
    @Id
    @Column(name = "nivel")
    private Integer nivel;

    @Column(name = "digitos", nullable = false)
    private Integer digitos;

    @Column(name = "usa_separador", nullable = false)
    private Boolean usaSeparador;

    @Column(name = "caracter_separador", length = 1)
    private String caracterSeparador;

    public NivelCuenta() {}

    public NivelCuenta(Integer nivel) {
        this.nivel = nivel;
    }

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
}
