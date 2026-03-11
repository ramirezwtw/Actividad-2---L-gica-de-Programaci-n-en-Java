package com.example;

public class VariablesYConstantes {
    public static void demostrarDeclaracionAsignacion() {
        int edad = 25;
        String nombre = "Java User";
        System.out.println("Nombre: " + nombre + ", Edad: " + edad);
    }

    public static void demostrarConvencionesNombres() {
        int numeroDeEstudiantes = 10; // camelCase
        System.out.println("Ejemplo de camelCase: numeroDeEstudiantes = " + numeroDeEstudiantes);
    }

    public static void demostrarConstantes() {
        final double PI = 3.14159;
        System.out.println("Constante PI: " + PI);
    }
}