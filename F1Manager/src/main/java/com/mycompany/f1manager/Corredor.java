/*
* Plantilla generada automáticamente por NetBeans para crear una clase.
*/
package com.mycompany.f1manager; // Indica el paquete al que pertenece esta clase
 
import javax.swing.JOptionPane; // Se importa JOptionPane para mostrar cuadros de diálogo al usuario
 
/*
Contenido obligatorio (según instrucciones del proyecto):
- Registro de corredores con validaciones y asociación al equipo.
- Asignación de corredor principal.
- Interacción completa con JOptionPane.
*/
public class Corredor { // Declaración de la clase Corredor
    // === Atributos privados del corredor ===
    private String nombreCorredor; // Nombre del corredor
    private String idCorredor;     // Identificador único del corredor
    private int numero;            // Número del corredor (ej. dorsal)
    private int experiencia;       // Nivel de experiencia (0-10)
    private int habilidad;         // Nivel de habilidad (0-10)
    private Equipos equipos;       // Asociación al equipo al que pertenece
 
    // === Constructor que recibe el número del corredor ===
    public Corredor(int numero) {
        // Se solicita el nombre del corredor hasta que sea válido (no vacío ni nulo)
        do {
            this.nombreCorredor = JOptionPane.showInputDialog("Ingrese el nombre del corredor:");
            if (this.nombreCorredor == null || this.nombreCorredor.trim().equals("")) {
                JOptionPane.showMessageDialog(null, "Nombre inválido. Intente nuevamente.");
            }
        } while (this.nombreCorredor == null || this.nombreCorredor.trim().equals(""));
        // Se asigna el número recibido por parámetro
        this.numero = numero;
        // === Validación de experiencia ===
        this.experiencia = -1; // Inicializa con un valor inválido
        while (experiencia < 0 || experiencia > 10) { // Se repite hasta que sea un número entre 0 y 10
            String input = JOptionPane.showInputDialog("Ingrese experiencia del corredor (0-10):");
            if (input != null && input.matches("\\d+")) { // Verifica que la entrada no sea nula y solo contenga dígitos
                experiencia = Integer.parseInt(input); // Convierte el texto a número entero
            }
        }
        // === Validación de habilidad ===
        this.habilidad = -1; // Inicializa con un valor inválido
        while (habilidad < 0 || habilidad > 10) { // Se repite hasta que sea un número entre 0 y 10
            String input = JOptionPane.showInputDialog("Ingrese habilidad del corredor (0-10):");
            if (input != null && input.matches("\\d+")) { // Verifica que la entrada no sea nula y numérica
                habilidad = Integer.parseInt(input); // Convierte la entrada en entero
            }
        }
        // Genera automáticamente un ID único para el corredor
        // (Este método debe existir en la clase GeneradorIDs)
        this.idCorredor = GeneradorIDs.generarIdCorredor();  
    }
    // === Métodos Getter (obtener valores de los atributos) ===
    public String getNombreCorredor() {
        return nombreCorredor; // Devuelve el nombre
    }
 
    public String getIdCorredor() {
        return idCorredor; // Devuelve el ID
    }
 
    public int getNumero() {
        return numero; // Devuelve el número asignado
    }
 
    public int getExperiencia() {
        return experiencia; // Devuelve la experiencia
    }
 
    public int getHabilidad() {
        return habilidad; // Devuelve la habilidad
    }
 
    public Equipos getEquipos() {
        return equipos; // Devuelve el equipo al que pertenece
    }
 
    // === Método Setter (modificar valores de los atributos) ===
    public void setEquipos(Equipos equipos) {
        this.equipos = equipos; // Permite asignar un equipo al corredor
    }
}