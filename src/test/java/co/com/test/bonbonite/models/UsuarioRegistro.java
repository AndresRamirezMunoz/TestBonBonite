package co.com.test.bonbonite.models;

import co.com.test.bonbonite.utils.EnumCampoActualizacion;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

import static co.com.test.bonbonite.utils.EnumCampoActualizacion.*;

public class UsuarioRegistro implements Serializable {

    private static final long serialVersionUID = 1L;
    private  String cedula;
    private String nombre;
    private String apellido;
    private String correo;
    private  String contrasena;
    private String fechaNacimiento;
    private String genero;
    private String telefono;

    public UsuarioRegistro() {
        String aleatorio = java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("ssmmHHddMM"));
        this.cedula = aleatorio;
        this.nombre = "Auto";
        this.apellido = "BonBonite";
        this.correo = "auto_" + aleatorio + "@mailinator.com";
        this.contrasena = "Qa123456*";
    }

    public String getCedula() {
        return cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getCorreo() {
        return correo;
    }

    public String getContrasena() {
        return contrasena;
    }

    public String getFechaNacimiento() {
        return fechaNacimiento;
    }

    public String getGenero() {
        return genero;
    }

    public String getTelefono() {
        return telefono;
    }

    @Override
    public String toString() {
        return "UsuarioRegistro{" +
                "nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", correo='" + correo + '\'' +
                ", contrasena='" + contrasena + '\'' +
                '}';
    }

    public void actualizarDatos(List<EnumCampoActualizacion> camposActualizar) {
        String aleatorio = java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("ssmmHHddMM"));
        String fecha = LocalDate.now().minusYears(20).format(DateTimeFormatter.ofPattern("ddMMyyyy"));
        String[] generos = {"Masculino", "Femenino", "Otro"};
        int indiceAleatorio = ThreadLocalRandom.current().nextInt(generos.length);
        nombre = camposActualizar.contains(NOMBRES) ? "Auto".concat(aleatorio) : nombre;
        apellido = camposActualizar.contains(APELLIDOS) ? "BonBonite".concat(aleatorio) : apellido;
        fechaNacimiento = camposActualizar.contains(FECHA_NACIMIENTO) ? fecha : fechaNacimiento;
        correo = camposActualizar.contains(CORREO) ? "auto_" + aleatorio + "@mailinator.com" : correo;
        genero = camposActualizar.contains(APELLIDOS) ? generos[indiceAleatorio] : genero;
        telefono = camposActualizar.contains(APELLIDOS) ? aleatorio : telefono;
    }
}

