package com.mycompany.f1manager; // Paquete donde se encuentra la clase
 
public class GeneradorIDs {
    // === Atributos estáticos ===
    // Se inicializan contadores que se comparten entre todos los objetos
    private static int contadorEquipos = 1;     // Contador de IDs para equipos
    private static int contadorCorredores = 1;  // Contador de IDs para corredores
 
    // === Método para generar un ID de equipo ===
    public static String generarIdEquipo() {
        // Formatea el ID con el prefijo "EQP-" seguido de un número de 5 dígitos con ceros a la izquierda
        String id = String.format("EQP-%05d", contadorEquipos);
        contadorEquipos++; // Incrementa el contador para el siguiente equipo
        return id;         // Devuelve el ID generado
    }
 
    // === Método para generar un ID de corredor ===
    public static String generarIdCorredor() {
        // Formatea el ID con el prefijo "DR-" seguido de un número de 5 dígitos con ceros a la izquierda
        String id = String.format("DR-%05d", contadorCorredores);
        contadorCorredores++; // Incrementa el contador para el siguiente corredor
        return id;            // Devuelve el ID generado
    }
}
