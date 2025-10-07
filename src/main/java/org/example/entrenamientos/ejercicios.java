package org.example.entrenamientos;

import org.example.atributos.AtributosGenerales;

import java.time.LocalDate;

public class ejercicios extends AtributosGenerales {

    private String nombreEjercicio;
    private String descripcion;
    private String musculoObjetivo;
    private Integer series;
    private Integer repeticiones;
    private Integer tiempoDescanso;
    private Integer maquinariaId;

    public ejercicios() {
    }

    public ejercicios(Integer id, LocalDate fechaCreacion, LocalDate fechaActualizacion, String estado, String nombreEjercicio, String descripcion, String musculoObjetivo, Integer series, Integer repeticiones, Integer tiempoDescanso, Integer maquinariaId) {
        super(id, fechaCreacion, fechaActualizacion, estado);
        this.nombreEjercicio = nombreEjercicio;
        this.descripcion = descripcion;
        this.musculoObjetivo = musculoObjetivo;
        this.series = series;
        this.repeticiones = repeticiones;
        this.tiempoDescanso = tiempoDescanso;
        this.maquinariaId = maquinariaId;
    }

    public String getNombreEjercicio() {
        return nombreEjercicio;
    }

    public void setNombreEjercicio(String nombreEjercicio) {
        this.nombreEjercicio = nombreEjercicio;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getMusculoObjetivo() {
        return musculoObjetivo;
    }

    public void setMusculoObjetivo(String musculoObjetivo) {
        this.musculoObjetivo = musculoObjetivo;
    }

    public Integer getSeries() {
        return series;
    }

    public void setSeries(Integer series) {
        this.series = series;
    }

    public Integer getRepeticiones() {
        return repeticiones;
    }

    public void setRepeticiones(Integer repeticiones) {
        this.repeticiones = repeticiones;
    }

    public Integer getTiempoDescanso() {
        return tiempoDescanso;
    }

    public void setTiempoDescanso(Integer tiempoDescanso) {
        this.tiempoDescanso = tiempoDescanso;
    }

    public Integer getMaquinariaId() {
        return maquinariaId;
    }

    public void setMaquinariaId(Integer maquinariaId) {
        this.maquinariaId = maquinariaId;
    }
}
