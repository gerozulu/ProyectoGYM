package org.example.pagos;

import org.example.atributos.AtributosGenerales;

import java.time.LocalDate;

public class Pagos extends AtributosGenerales {

    private Double monto;
    private String metodoPago;
    private String fechaPago;
    private String referencia;
    private String estadoPago;
    private Integer usuarioId;
    private Integer membresiaId;


    public Pagos() {
    }

    public Pagos(Integer id, LocalDate fechaCreacion, LocalDate fechaActualizacion, String estado, Double monto, String metodoPago, String fechaPago, String referencia, String estadoPago, Integer usuarioId, Integer membresiaId) {
        super(id, fechaCreacion, fechaActualizacion, estado);
        this.monto = monto;
        this.metodoPago = metodoPago;
        this.fechaPago = fechaPago;
        this.referencia = referencia;
        this.estadoPago = estadoPago;
        this.usuarioId = usuarioId;
        this.membresiaId = membresiaId;
    }

    public Double getMonto() {
        return monto;
    }

    public void setMonto(Double monto) {
        this.monto = monto;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public String getFechaPago() {
        return fechaPago;
    }

    public void setFechaPago(String fechaPago) {
        this.fechaPago = fechaPago;
    }

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }

    public String getEstadoPago() {
        return estadoPago;
    }

    public void setEstadoPago(String estadoPago) {
        this.estadoPago = estadoPago;
    }

    public Integer getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(Integer usuarioId) {
        this.usuarioId = usuarioId;
    }

    public Integer getMembresiaId() {
        return membresiaId;
    }

    public void setMembresiaId(Integer membresiaId) {
        this.membresiaId = membresiaId;
    }
}
