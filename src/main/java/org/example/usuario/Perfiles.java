package org.example.usuario;

import org.example.atributos.AtributosGenerales;

import java.time.LocalDate;

public class Perfiles extends AtributosGenerales {
    private Double altura;
    private Double peso;
    private String objetivo;
    private String nivel;
    private String historialLesiones;
    private Integer usuarioId;

    public Perfiles() {
    }

    public Perfiles(Integer id, LocalDate fechaCreacion, LocalDate fechaActualizacion, String estado, Double altura, Double peso, String objetivo, String nivel, String historialLesiones, Integer usuarioId) {
        super(id, fechaCreacion, fechaActualizacion, estado);
        this.altura = altura;
        this.peso = peso;
        this.objetivo = objetivo;
        this.nivel = nivel;
        this.historialLesiones = historialLesiones;
        this.usuarioId = usuarioId;
    }

    public Double getAltura() {
        return altura;
    }

    public void setAltura(Double altura) {
        this.altura = altura;
    }

    public Double getPeso() {
        return peso;
    }

    public void setPeso(Double peso) {
        this.peso = peso;
    }

    public String getObjetivo() {
        return objetivo;
    }

    public void setObjetivo(String objetivo) {
        this.objetivo = objetivo;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    public String getHistorialLesiones() {
        return historialLesiones;
    }

    public void setHistorialLesiones(String historialLesiones) {
        this.historialLesiones = historialLesiones;
    }

    public Integer getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(Integer usuarioId) {
        this.usuarioId = usuarioId;
    }
}
