package org.latacunga.entity;

import org.latacunga.util.EsquemaConfig;
import javax.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "cuentas_contables", schema = EsquemaConfig.capacitacion)
public class CuentaContable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cuenta")
    private Long idCuenta;

    @Column(name = "codigo", unique = true, nullable = false, length = 50)
    private String codigo;

    @Column(name = "descripcion", nullable = false, length = 255)
    private String descripcion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_nivel", nullable = false)
    private NivelCuenta nivelCuenta;

    @Column(name = "tipo", nullable = false, length = 1)
    private String tipo;

    @Column(name = "debitos", precision = 15, scale = 2)
    private BigDecimal debitos = BigDecimal.ZERO;

    @Column(name = "creditos", precision = 15, scale = 2)
    private BigDecimal creditos = BigDecimal.ZERO;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cuenta_padre")
    private CuentaContable cuentaPadre;

    public CuentaContable() {}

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

    public NivelCuenta getNivelCuenta() {
        return nivelCuenta;
    }

    public void setNivelCuenta(NivelCuenta nivelCuenta) {
        this.nivelCuenta = nivelCuenta;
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

    public CuentaContable getCuentaPadre() {
        return cuentaPadre;
    }

    public void setCuentaPadre(CuentaContable cuentaPadre) {
        this.cuentaPadre = cuentaPadre;
    }
}
