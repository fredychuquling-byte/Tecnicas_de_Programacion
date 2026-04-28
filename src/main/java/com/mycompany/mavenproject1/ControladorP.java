/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author FREDY
 */
public class ControladorP {
import java.util.ArrayList;
import java.util.List;

public class PacienteController {
    private List<Paciente> listaPacientes;

    public PacienteController() {
        this.listaPacientes = new ArrayList<>();
    }

    // Método para agregar objetos a la lista
    public void agregarPaciente(Paciente paciente) {
        listaPacientes.add(paciente);
        System.out.println("Paciente agregado con éxito de forma segura.");
    }

    // Método para listar todos los objetos agregados
    public void listarPacientes() {
        if (listaPacientes.isEmpty()) {
            System.out.println("El registro está vacío.");
            return;
        }
        System.out.println("\n--- LISTA DE PACIENTES REGISTRADOS ---");
        for (Paciente p : listaPacientes) {
            System.out.println(p.toString());
        }
    }
}
}
