package org.example.entrenamientos;

import org.example.atributos.AtributosGenerales;

import java.time.LocalDate;

public class Rutinas extends AtributosGenerales {
    private String nombreRutina;
    private String descripcion;
    private Integer duracionSemanas;
    private String nivelDificultad;
    private String tipo;


    public Rutinas() {
    }

    public Rutinas(Integer id, LocalDate fechaCreacion, LocalDate fechaActualizacion, String estado, String nombreRutina, String descripcion, Integer duracionSemanas, String nivelDificultad, String tipo) {
        super(id, fechaCreacion, fechaActualizacion, estado);
        this.nombreRutina = nombreRutina;
        this.descripcion = descripcion;
        this.duracionSemanas = duracionSemanas;
        this.nivelDificultad = nivelDificultad;
        this.tipo = tipo;
    }

    public String getNombreRutina() {
        return nombreRutina;
    }

    public void setNombreRutina(String nombreRutina) {
        this.nombreRutina = nombreRutina;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Integer getDuracionSemanas() {
        return duracionSemanas;
    }

    public void setDuracionSemanas(Integer duracionSemanas) {
        this.duracionSemanas = duracionSemanas;
    }

    public String getNivelDificultad() {
        return nivelDificultad;
    }

    public void setNivelDificultad(String nivelDificultad) {
        this.nivelDificultad = nivelDificultad;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}
