package org.example.pagos;

import org.example.atributos.AtributosGenerales;

import java.time.LocalDate;

public class Membresias extends AtributosGenerales {

    private String tipoMembresia;
    private Double precio;
    private Integer duracionDias;
    private String beneficios;


    public Membresias() {
    }

    public Membresias(Integer id, LocalDate fechaCreacion, LocalDate fechaActualizacion, String estado, String tipoMembresia, Double precio, Integer duracionDias, String beneficios) {
        super(id, fechaCreacion, fechaActualizacion, estado);
        this.tipoMembresia = tipoMembresia;
        this.precio = precio;
        this.duracionDias = duracionDias;
        this.beneficios = beneficios;
    }

    public String getTipoMembresia() {
        return tipoMembresia;
    }

    public void setTipoMembresia(String tipoMembresia) {
        this.tipoMembresia = tipoMembresia;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public Integer getDuracionDias() {
        return duracionDias;
    }

    public void setDuracionDias(Integer duracionDias) {
        this.duracionDias = duracionDias;
    }

    public String getBeneficios() {
        return beneficios;
    }

    public void setBeneficios(String beneficios) {
        this.beneficios = beneficios;
    }
}
