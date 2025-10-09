package org.example.usuario;

import org.example.atributos.AtributosGenerales;

import java.time.LocalDate;

public class Usuario extends AtributosGenerales {

    private String nombre;
    private String apellido;
    private String correo;
    private String contrasena;
    private String rol;
    private String telefono;
    private String fechaNacimiento;

    public Usuario() {
    }

    public Usuario(Integer id, LocalDate fechaCreacion, LocalDate fechaActualizacion, String estado, String nombre, String apellido, String correo, String contrasena, String rol, String telefono, String fechaNacimiento) {
        super(id, fechaCreacion, fechaActualizacion, estado);
        this.nombre = nombre;
        this.apellido = apellido;
        this.correo = correo;
        this.contrasena = contrasena;
        this.rol = rol;
        this.telefono = telefono;
        this.fechaNacimiento = fechaNacimiento;

    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(String fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }
}
