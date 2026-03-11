package com.example;

public class TiposDeDatosPrimitivos {
    public static void demostrarEnteros() {
        byte b = 127;
        short s = 32767;
        int i = 2147483647;
        long l = 9223372036854775807L;
        System.out.println("Enteros: byte " + b + ", short " + s + ", int " + i + ", long " + l);
    }

    public static void demostrarFlotantes() {
        float f = 10.5f;
        double d = 20.99;
        System.out.println("Flotantes: float " + f + ", double " + d);
    }

    public static void demostrarCaracteres() {
        char letra = 'A';
        System.out.println("Caracter: " + letra);
    }

    public static void demostrarBooleanos() {
        boolean esJavaDivertido = true;
        System.out.println("¿Es Java divertido? " + esJavaDivertido);
    }
}