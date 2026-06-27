package org.latacunga.dto;

import java.io.Serializable;
import java.math.BigDecimal;

public class CuentaContableDto implements Serializable {
    private Long idCuenta;
    private String codigo;
    private String descripcion;
    private Integer idNivel;
    private String tipo;
    private BigDecimal debitos;
    private BigDecimal creditos;
    private Long idCuentaPadre;

    public CuentaContableDto() {}

    public Long getIdCuenta() {
        return idCuenta;
    }

    public void setIdCuenta(Long idCuenta) {
        this.idCuenta = idCuenta;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Integer getIdNivel() {
        return idNivel;
    }

    public void setIdNivel(Integer idNivel) {
        this.idNivel = idNivel;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public BigDecimal getDebitos() {
        return debitos;
    }

    public void setDebitos(BigDecimal debitos) {
        this.debitos = debitos;
    }

    public BigDecimal getCreditos() {
        return creditos;
    }

    public void setCreditos(BigDecimal creditos) {
        this.creditos = creditos;
    }

    public Long getIdCuentaPadre() {
        return idCuentaPadre;
    }

    public void setIdCuentaPadre(Long idCuentaPadre) {
        this.idCuentaPadre = idCuentaPadre;
    }

    @Override
    public String toString() {
        return "CuentaContableDto{" +
                "idCuenta=" + idCuenta +
                ", codigo='" + codigo + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", idNivel=" + idNivel +
                ", tipo='" + tipo + '\'' +
                ", debitos=" + debitos +
                ", creditos=" + creditos +
                ", idCuentaPadre=" + idCuentaPadre +
                '}';
    }
}
