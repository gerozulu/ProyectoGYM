package org.example.usuario;

import org.example.atributos.AtributosGenerales;

import java.time.LocalDate;

public class Empleados extends AtributosGenerales {
    private String cargo;
    private Double salario;
    private String horarioTrabajo;
    private String especialidad;

    public Empleados() {
    }

    public Empleados(Integer id, LocalDate fechaCreacion, LocalDate fechaActualizacion, String estado, String cargo, Double salario, String horarioTrabajo, String especialidad) {
        super(id, fechaCreacion, fechaActualizacion, estado);
        this.cargo = cargo;
        this.salario = salario;
        this.horarioTrabajo = horarioTrabajo;
        this.especialidad = especialidad;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public Double getSalario() {
        return salario;
    }

    public void setSalario(Double salario) {
        this.salario = salario;
    }

    public String getHorarioTrabajo() {
        return horarioTrabajo;
    }

    public void setHorarioTrabajo(String horarioTrabajo) {
        this.horarioTrabajo = horarioTrabajo;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
}
