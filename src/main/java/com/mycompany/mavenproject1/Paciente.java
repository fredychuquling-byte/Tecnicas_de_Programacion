/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author FREDY
 */
public class Paciente {
    public class Paciente {
    private String nombreCompleto;
    private String tipoDocumento;
    private String numeroIdentificacion;
    private int edad;
    private String tipoSangre;
    private String alergias;
    private String correo;
    private String telefono;

    // Constructor vacío
    public Paciente() {}

    // Constructor con parámetros
    public Paciente(String nombreCompleto, String tipoDocumento, String numeroIdentificacion, 
                    int edad, String tipoSangre, String alergias, String correo, String telefono) {
        setNombreCompleto(nombreCompleto);
        setTipoDocumento(tipoDocumento);
        setNumeroIdentificacion(numeroIdentificacion);
        setEdad(edad);
        setTipoSangre(tipoSangre);
        setAlergias(alergias);
        setCorreo(correo);
        setTelefono(telefono);
    }

    // --- ENCAPSULAMIENTO Y VALIDACIONES ---

    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) {
        if (nombreCompleto == null || nombreCompleto.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        this.nombreCompleto = nombreCompleto;
    }

    public String getTipoDocumento() { return tipoDocumento; }
    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public String getNumeroIdentificacion() { return numeroIdentificacion; }
    public void setNumeroIdentificacion(String numeroIdentificacion) {
        if (numeroIdentificacion == null || numeroIdentificacion.trim().isEmpty()) {
            throw new IllegalArgumentException("El ID no puede estar vacío.");
        }
        // Validación basada en el caso: evitar IDs recortados
        if (tipoDocumento.equalsIgnoreCase("DNI") && numeroIdentificacion.length() != 8) {
            throw new IllegalArgumentException("El DNI debe tener exactamente 8 dígitos.");
        }
        this.numeroIdentificacion = numeroIdentificacion;
    }

    public int getEdad() { return edad; }
    public void setEdad(int edad) {
        if (edad < 0 || edad > 120) {
            throw new IllegalArgumentException("Edad inconsistente o inválida.");
        }
        this.edad = edad;
    }

    public String getTipoSangre() { return tipoSangre; }
    public void setTipoSangre(String tipoSangre) {
        if (tipoSangre == null || tipoSangre.trim().isEmpty()) {
            throw new IllegalArgumentException("El tipo de sangre es obligatorio.");
        }
        this.tipoSangre = tipoSangre;
    }

    public String getAlergias() { return alergias; }
    public void setAlergias(String alergias) {
        if (alergias == null || alergias.trim().isEmpty()) {
            throw new IllegalArgumentException("Las alergias son obligatorias (escriba 'Ninguna' si no tiene).");
        }
        this.alergias = alergias;
    }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) {
        // Validación solicitada por Mateo en la historia
        if (!correo.contains("@") || correo.endsWith(".con")) {
            throw new IllegalArgumentException("Formato de correo inválido.");
        }
        this.correo = correo;
    }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    // --- MÉTODOS DEL NEGOCIO ---
    public void emitirAlertasMedicas() {
        System.out.println("--- ALERTA MÉDICA ---");
        System.out.println("Paciente: " + nombreCompleto);
        System.out.println("Tipo de Sangre: " + tipoSangre);
        System.out.println("Alergias: " + alergias);
        System.out.println("---------------------");
    }

    @Override
    public String toString() {
        return "ID: " + numeroIdentificacion + " | Nombre: " + nombreCompleto + " | Sangre: " + tipoSangre + " | Alergias: " + alergias;
    }
    }
}
