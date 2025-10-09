package org.example.inventario;

import org.example.atributos.AtributosGenerales;

import java.time.LocalDate;

public class Maquinaria extends AtributosGenerales {

    private String nombreMaquina;
    private String tipo;
    private String marca;
    private String estadoMaquina;
    private String ubicacion;
    private String fechaMantenimiento;
    private Integer sedeId;

    public Maquinaria() {
    }

    public Maquinaria(Integer id, LocalDate fechaCreacion, LocalDate fechaActualizacion, String estado, String nombreMaquina, String tipo, String marca, String estadoMaquina, String ubicacion, String fechaMantenimiento, Integer sedeId) {
        super(id, fechaCreacion, fechaActualizacion, estado);
        this.nombreMaquina = nombreMaquina;
        this.tipo = tipo;
        this.marca = marca;
        this.estadoMaquina = estadoMaquina;
        this.ubicacion = ubicacion;
        this.fechaMantenimiento = fechaMantenimiento;
        this.sedeId = sedeId;
    }

    public String getNombreMaquina() {
        return nombreMaquina;
    }

    public void setNombreMaquina(String nombreMaquina) {
        this.nombreMaquina = nombreMaquina;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getEstadoMaquina() {
        return estadoMaquina;
    }

    public void setEstadoMaquina(String estadoMaquina) {
        this.estadoMaquina = estadoMaquina;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public String getFechaMantenimiento() {
        return fechaMantenimiento;
    }

    public void setFechaMantenimiento(String fechaMantenimiento) {
        this.fechaMantenimiento = fechaMantenimiento;
    }

    public Integer getSedeId() {
        return sedeId;
    }

    public void setSedeId(Integer sedeId) {
        this.sedeId = sedeId;
    }
}
