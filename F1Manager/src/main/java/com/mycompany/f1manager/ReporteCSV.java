/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.f1manager;

import javax.swing.JOptionPane;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.PrintWriter;
/**
 *
 * @author Javier
 */
public class ReporteCSV {

    // === Método para preparar texto en formato CSV ===
    private static String escapar(String escaparTexto) {
        if (escaparTexto == null) return ""; //Si es nulo, devuelve cadena vacía
        String texto = escaparTexto.replace("\"", "\"\""); //Reemplaza comillas dobles por comillas dobles duplicadas
        if (texto.indexOf(',') != -1 || texto.indexOf('\n') != -1 || texto.indexOf('"') != -1) {
            return "\"" + texto + "\""; //Si contiene coma, salto de línea o comillas, se rodea con comillas
        }
        return texto; // Devuelve el texto preparado
    }
    
    // === Exporta la lista de equipos a un archivo CSV ===
    public static boolean exportarEquiposCSV(ArrayList<Equipos> equipos, String archivo) {
        if (equipos == null || archivo == null || archivo.trim().equals("")) return false;//Validación de parámetros

        boolean hayDatos = false; //Bloque de codigo que nos ayuda a revisar si hay equipos creados
        for (int i = 0; i < equipos.size(); i++) {
            if (equipos.get(i) != null) { hayDatos = true; break; } //Si encuentra al menos un equipo válido
        }
        if (!hayDatos) {
            JOptionPane.showMessageDialog(null, "No hay equipos registrados para exportar."); //Mensaje que se muestra si no hay equipos registrados
            return false;
        }
        
        PrintWriter escritor = null; // Variable utilizada para para escribir en el archivo
        try {
            escritor = new PrintWriter(new FileWriter(archivo)); // Crea el archivo (sobrescribe si ya existe uno)
            escritor.println("ID,Nombre Equipo,Performance,Presupuesto");// Encabezados del CSV (Formato)

            for (int i = 0; i < equipos.size(); i++) {
                Equipos e = equipos.get(i); //Obtiene equipo actual
                if (e == null) continue; //Si es nulo, lo salta
                String id = escapar("" + e.getIdEquipo()); // Convierte y prepara el ID
                String nombre = escapar(e.getNombreEquipo());// Prepara el nombre para exportarlo
                String performance = escapar("" + e.getPerformance());// Prepara el performance para exportarlo
                String presupuesto = escapar("" + e.getPresupuesto()); // Prepara el presupuesto para exportarlo
                String linea = id + "," + nombre + "," + performance + "," + presupuesto;// Construye la línea del reporte CSV
                escritor.println(linea);// Escribe en el archivo
            }

            escritor.flush(); // Fuerza a guardar en el disco
            JOptionPane.showMessageDialog(null, "Reporte de equipos exportado correctamente: " + archivo);
            return true; // Retorna éxito en caso de que se haya exportado el reporte satisfactoriamente
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al exportar equipos: " + ex.getMessage()); //Mensaje de error en caso de que haya fallado el exporte
            return false;
        } finally {
            if (escritor != null) escritor.close();// Cierra el archivo
        }
    }
    
    // === Exporta la lista de corredores a un archivo CSV ===
    public static boolean exportarCorredoresCSV(ArrayList<Equipos> equipos, String archivo) {
        if (equipos == null || archivo == null || archivo.trim().equals("")) return false;// Validación de parámetros
        PrintWriter escritor = null;// Objeto escritor

        boolean hayCorredores = false;// Bloque de codigo que valida si existen corredores
        for (int i = 0; i < equipos.size(); i++) {
            Equipos e = equipos.get(i);
            if (e != null && e.getCorredores() != null && !e.getCorredores().isEmpty()) {// Si hay al menos un corredor
                hayCorredores = true;
                break;
            }
        }
        if (!hayCorredores) {
            JOptionPane.showMessageDialog(null, "No hay corredores registrados para exportar.");// Si no existen corredores
            return false;
        }
        
        try {
            escritor = new PrintWriter(new FileWriter(archivo));// Crea archivo CSV
            escritor.println("ID,Nombre,Numero,Equipo,Experiencia,Habilidad");// Encabezados del CSV (Formato)

            for (int i = 0; i < equipos.size(); i++) {
                Equipos e = equipos.get(i);// Obtiene equipo
                if (e == null) continue;
                String nombreEquipo = escapar(e.getNombreEquipo());// Escapa nombre del equipo
                ArrayList<Corredor> lista = e.getCorredores();// Lista de corredores
                if (lista == null) continue;

                for (int j = 0; j < lista.size(); j++) {
                    Corredor c = lista.get(j);// Corredor actual
                    if (c == null) continue;
                    String id   = escapar("" + c.getIdCorredor()); // Prepara ID para ser exportado
                    String nom  = escapar(c.getNombreCorredor());// Prepara nombre para ser exportado
                    String num  = escapar("" + c.getNumero());// Prepara número para ser exportado
                    String exp  = escapar("" + c.getExperiencia());// Prepara experiencia para ser exportada
                    String hab  = escapar("" + c.getHabilidad());// Prepara habilidad para ser exportada
                    escritor.println(id + "," + nom + "," + num + "," + nombreEquipo + "," + exp + "," + hab); // Escribe línea CSV
                }
            }

            escritor.flush();// Guarda en disco
            JOptionPane.showMessageDialog(null, "Reporte de corredores exportado correctamente: " + archivo);
            return true;
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al exportar corredores: " + ex.getMessage());// En caso de error al momento de exportar
            return false;
        } finally {
            if (escritor != null) escritor.close();// Cierra archivo
        }
    }
    
    // === Exporta una carrera al archivo carreras.csv (una fila por carrera) ===
    public static boolean exportarCarreraCSV(String archivo,
                                       String nombreCarrera,
                                       int vueltas,
                                       String nombreEquipoGanador,
                                       String nombreCorredorGanador,
                                       double tiempoSegundos) {
        PrintWriter escritor = null;// Escritor para el archivo
        try {
            java.io.File f = new java.io.File(archivo);// Archivo donde se guardará
            boolean existeConContenido = f.exists() && f.length() > 0;// Verifica si ya existe y tiene contenido

            escritor = new PrintWriter(new java.io.FileWriter(f, true));// Se abre en modo append (agregar al final)

            if (!existeConContenido) {// Si es nuevo o vacío
                escritor.println("Carrera,Vueltas,Distancia,Equipo Ganador,Corredor Ganador,Tiempo Total");// Encabezados (formato)
            }

            int distancia = vueltas * 15;// Calcula distancia (15 km por vuelta)
            String tiempo = String.format("%.2f", tiempoSegundos).replace(',', '.');// Formatea tiempo con 2 decimales y punto decimal

            String linea = nombreCarrera + "," + vueltas + "," + distancia + ","// Construye la fila CSV
                         + nombreEquipoGanador + "," + nombreCorredorGanador + "," + tiempo;

            escritor.println(linea);// Escribe en el archivo
            escritor.flush();// Fuerza guardado
            return true;// Éxito
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "No se pudo escribir carreras.csv");// Mensaje de error
            return false;
        } finally {
            if (escritor != null) escritor.close();// Cierra escritor
        }
    }
}


