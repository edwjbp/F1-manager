/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.f1manager;

/**
 *
 * @author naomy
 */

import javax.swing.*; // Importa JOptionPane para cuadros de diálogo
import java.util.*;   // Importa utilidades como ArrayList y List

public class SimulacionCarrera {

    public static void iniciarCarrera(ArrayList<Equipos> listaEquipos) {
        
         // === Validar que cada equipo tenga corredor principal ===
    for (Equipos eq : listaEquipos) { // Recorre todos los equipos
        if (eq.getCorredorPrincipal() == null) { // Si un equipo no tiene corredor principal
            JOptionPane.showMessageDialog(null, "No se puede correr: el equipo " + eq.getNombreEquipo() + " no tiene corredor principal."); // Mensaje de error
            return; // Detiene la ejecución de la carrera
        }
    }
        // === Filtrar corredores principales ===
        List<Corredor> participantes = new ArrayList<>(); // Lista de corredores principales
        List<Equipos> equiposParticipantes = new ArrayList<>(); // Lista de equipos participantes

        for (Equipos eq : listaEquipos) { // Recorre todos los equipos
            if (eq.getCorredorPrincipal() != null) { // Verifica si el equipo tiene corredor principal
                participantes.add(eq.getCorredorPrincipal()); // Agrega el corredor principal
                equiposParticipantes.add(eq); // Agrega el equipo correspondiente
            }
        }

        // === Validar mínimo de corredores ===
        if (participantes.size() < 2) { // Si hay menos de 2 corredores principales
            JOptionPane.showMessageDialog(null, "Deben haber mínimo dos corredores principales asignados!"); // Mensaje de error
            return; // No se puede iniciar la carrera
        }

        // === Validar nombre de la carrera ===
        String nombreCarrera; // Variable para almacenar el nombre
        do {
            nombreCarrera = JOptionPane.showInputDialog("Nombre del Gran Premio:"); // Solicita nombre de la carrera
            if (nombreCarrera == null || nombreCarrera.trim().isEmpty()) return; // Si está vacío o nulo, termina
            if (nombreCarrera.equals("")) JOptionPane.showMessageDialog(null, "El nombre no puede estar vacío!"); // Valida que no esté vacío
        } while (nombreCarrera.equals("")); // Repite mientras sea vacío

        // === Registrar cantidad de vueltas ===
        int vueltas = -1; // Inicializa con valor inválido
        while (vueltas <= 0) { // Se repite hasta que el número sea mayor que 0
            String cantidadVueltas = JOptionPane.showInputDialog(null, "Ingrese el número de vueltas: "); // Pide vueltas
            if (cantidadVueltas == null) return; // Si es null, termina
            if (cantidadVueltas.matches("\\d+")) { // Verifica que sea un número
                vueltas = Integer.parseInt(cantidadVueltas); // Convierte a entero
                if (vueltas <= 0) JOptionPane.showMessageDialog(null, "El número debe ser mayor que 0."); // Valida mayor que 0
            } else {
                JOptionPane.showMessageDialog(null, "Ingrese un número válido."); // Si no es número válido
            }
        }

        // === Cálculos matemáticos de la carrera ===
        double kmPorVuelta = 15.0; // Distancia fija por vuelta
        int numero = participantes.size(); // Cantidad de corredores
        double[] tiempoTotal = new double[numero]; // Arreglo con los tiempos totales
        int[] experiencia = new int[numero]; // Arreglo con experiencia de cada corredor

        for (int i = 0; i < numero; i++) { // Recorre corredores
            Corredor corredor = participantes.get(i); // Obtiene corredor actual
            Equipos equipo = equiposParticipantes.get(i); // Obtiene equipo del corredor

            double coeficiente = (corredor.getHabilidad() * 0.20) + (corredor.getExperiencia() * 0.25) + (equipo.getPerformance() * 0.55); // Fórmula del coeficiente
            double velocidad = 200.0 * coeficiente; // Velocidad base multiplicada por coeficiente

            if (corredor.getHabilidad() == 10) velocidad *= 1.05; // Regla: si tiene habilidad máxima, +5%
            if (corredor.getExperiencia() < 3) velocidad *= 0.90; // Regla: si tiene poca experiencia, -10%

            double tiempoVuelta = kmPorVuelta / velocidad; // Tiempo de una vuelta
            tiempoTotal[i] = (tiempoVuelta * vueltas) * 3600; // Convierte a segundos el total
            experiencia[i] = corredor.getExperiencia(); // Guarda experiencia para desempates
        }

        // === Ordenamiento burbuja por tiempo total (y desempate por experiencia) ===
        for (int i = 0; i < numero - 1; i++) {
            for (int j = 0; j < numero - i - 1; j++) {
                boolean cambio = false; // Bloque de codigo para saber si hay que intercambiar
                if (tiempoTotal[j] > tiempoTotal[j + 1]) cambio = true; // Si el tiempo es mayor, intercambia
                else if (tiempoTotal[j] == tiempoTotal[j + 1]) // Si los tiempos son iguales
                    if (experiencia[j] < experiencia[j + 1]) cambio = true; // Gana el de mayor experiencia

                if (cambio) { // Si hay intercambio
                    double t = tiempoTotal[j]; tiempoTotal[j] = tiempoTotal[j + 1]; tiempoTotal[j + 1] = t; // Intercambia tiempos
                    int exp = experiencia[j]; experiencia[j] = experiencia[j + 1]; experiencia[j + 1] = exp; // Intercambia experiencia
                    Corredor corredorTemp = participantes.get(j); participantes.set(j, participantes.get(j + 1)); participantes.set(j + 1, corredorTemp); // Intercambia corredores
                    Equipos equipoTemp = equiposParticipantes.get(j); equiposParticipantes.set(j, equiposParticipantes.get(j + 1)); equiposParticipantes.set(j + 1, equipoTemp); // Intercambia equipos
                }
            }
        }

        // === Ganador y equipo ganador ===
        Corredor ganador = participantes.get(0); // Corredor en primera posición
        Equipos equipoGanador = equiposParticipantes.get(0); // Equipo del ganador
        double tiempoGanadorSeg = tiempoTotal[0]; // Tiempo en segundos del ganador

        // === Guardar resultados en carreras.csv ===
        ReporteCSV.exportarCarreraCSV( // Llama al método de exportación
            "carreras.csv",
            nombreCarrera,
            vueltas,
            equipoGanador.getNombreEquipo(),
            ganador.getNombreCorredor(),
            tiempoGanadorSeg
        );

        // === Mostrar Podio ===
        String podio = "===== PODIO FINAL =====\n"; // Encabezado del podio
        podio += nombreCarrera + " - " + vueltas + " vueltas\n\n"; // Nombre de carrera y vueltas

        int puestos; // Número de posiciones a mostrar
        if (participantes.size() < 3) puestos = participantes.size(); // Si hay menos de 3 corredores
        else puestos = 3; // Si hay 3 o más, solo se muestran los primeros 3

        for (int i = 0; i < puestos; i++) { // Recorre los primeros lugares
            podio += (i + 1) + "° " + equiposParticipantes.get(i).getNombreEquipo() + " - " + participantes.get(i).getNombreCorredor() + "\n"; // Agrega línea al podio
        }

        podio += "\nGran Premio Finalizado!"; // Mensaje final
        JOptionPane.showMessageDialog(null, podio); // Muestra el podio en ventana
    }
}

