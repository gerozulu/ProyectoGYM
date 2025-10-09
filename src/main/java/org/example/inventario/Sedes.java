package org.example.inventario;

import org.example.atributos.AtributosGenerales;

import java.time.LocalDate;

public class Sedes extends AtributosGenerales {

    private String nombreSede;
    private String direccion;
    private String telefonoContacto;
    private String horarioApertura;
    private String horarioCierre;

    public Sedes() {
    }

    public Sedes(Integer id, LocalDate fechaCreacion, LocalDate fechaActualizacion, String estado, String nombreSede, String direccion, String telefonoContacto, String horarioApertura, String horarioCierre) {
        super(id, fechaCreacion, fechaActualizacion, estado);
        this.nombreSede = nombreSede;
        this.direccion = direccion;
        this.telefonoContacto = telefonoContacto;
        this.horarioApertura = horarioApertura;
        this.horarioCierre = horarioCierre;
    }

    public String getNombreSede() {
        return nombreSede;
    }

    public void setNombreSede(String nombreSede) {
        this.nombreSede = nombreSede;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefonoContacto() {
        return telefonoContacto;
    }

    public void setTelefonoContacto(String telefonoContacto) {
        this.telefonoContacto = telefonoContacto;
    }

    public String getHorarioApertura() {
        return horarioApertura;
    }

    public void setHorarioApertura(String horarioApertura) {
        this.horarioApertura = horarioApertura;
    }

    public String getHorarioCierre() {
        return horarioCierre;
    }

    public void setHorarioCierre(String horarioCierre) {
        this.horarioCierre = horarioCierre;
    }
}
