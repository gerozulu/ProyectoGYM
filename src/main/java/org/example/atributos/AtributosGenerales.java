package org.example.atributos;

import java.time.LocalDate;

public class AtributosGenerales {

    private Integer id;
    private LocalDate fechaCreacion;
    private LocalDate fechaActualizacion;
    private String estado;

    public AtributosGenerales() {
    }

    public AtributosGenerales(Integer id, LocalDate fechaCreacion, LocalDate fechaActualizacion, String estado) {
        this.id = id;
        this.fechaCreacion = fechaCreacion;
        this.fechaActualizacion = fechaActualizacion;
        this.estado = estado;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDate getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDate fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public LocalDate getFechaActualizacion() {
        return fechaActualizacion;
    }

    public void setFechaActualizacion(LocalDate fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }


}
