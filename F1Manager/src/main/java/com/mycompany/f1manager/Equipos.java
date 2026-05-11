package com.mycompany.f1manager; // Paquete al que pertenece la clase
 
import javax.swing.JOptionPane; // Importa JOptionPane para interacción con el usuario (ventanas emergentes)
import java.util.ArrayList;     // Importa ArrayList para manejar listas dinámicas
 
public class Equipos {
    // === Atributos ===
    private String nombreEquipo;           // Nombre del equipo
    private String idEquipo;               // Identificador único del equipo
    private ArrayList<Corredor> corredores; // Lista de corredores asociados a este equipo
    private Corredor corredorPrincipal;     // Corredor principal designado
    private int performance;               // Nivel de performance (0-10)
    private double presupuesto;            // Presupuesto del equipo
 
    // === Constructor ===
    public Equipos() {
        // Se pide el nombre del equipo hasta que no esté vacío o nulo
        do {
            this.nombreEquipo = JOptionPane.showInputDialog("Ingrese el nombre del equipo:");
        } while (this.nombreEquipo == null || this.nombreEquipo.trim().equals(""));
 
        // Validación de performance: debe estar entre 0 y 10
        do {
            String perfo = JOptionPane.showInputDialog("Ingrese el nivel de performance (0 a 10):");
            if (perfo != null && perfo.matches("\\d+")) { // Solo acepta números enteros
                performance = Integer.parseInt(perfo);
            }
        } while (performance < 0 || performance > 10);
 
        // Validación de presupuesto: debe ser un número decimal mayor a 0
        do {
            String presu = JOptionPane.showInputDialog("Ingrese el presupuesto del equipo:");
            if (presu != null && presu.matches("\\d+(\\.\\d+)?")) { // Acepta enteros y decimales
                presupuesto = Double.parseDouble(presu);
            }
        } while (presupuesto <= 0);
        // Se genera un ID único para el equipo (requiere clase GeneradorIDs)
        this.idEquipo = GeneradorIDs.generarIdEquipo();
 
        // Inicializa la lista de corredores vacía
        this.corredores = new ArrayList<>();
    }
 
    // === Método para registrar un nuevo corredor ===
    public void agregarCorredor(ArrayList<Integer> numerosGlobales) {
        // Solo se permiten 2 corredores por equipo
        if (corredores.size() >= 2) {
            JOptionPane.showMessageDialog(null, "Este equipo ya tiene 2 corredores.");
            return;
        }
 
        boolean numeroRepetido;
        int numero = -1;
 
        // Validación para que el número del corredor no esté repetido en toda la competencia
        do {
            numeroRepetido = false;
            String num = JOptionPane.showInputDialog("Ingrese el número del corredor:");
 
            if (num != null && num.matches("\\d+")) { // Si es un número válido
                numero = Integer.parseInt(num);
 
                if (numerosGlobales.contains(numero)) { // Verifica que no se repita globalmente
                    JOptionPane.showMessageDialog(null, "Ese número ya está registrado. Ingrese otro numero distinto.");
                    numeroRepetido = true;
                }
            } else { // Si la entrada no es válida
                JOptionPane.showMessageDialog(null, "Entrada inválida. Intente de nuevo.");
                numeroRepetido = true;
            }
 
        } while (numeroRepetido);
 
        // Se crea el nuevo corredor y se asocia al equipo actual
        Corredor nuevo = new Corredor(numero);
        nuevo.setEquipos(this);
        corredores.add(nuevo); // Se añade a la lista de corredores del equipo
        numerosGlobales.add(numero); // Se añade el número a la lista global para que no se repita
 
        JOptionPane.showMessageDialog(null, "Corredor agregado correctamente.");
    }
 
    // === Método para eliminar corredores existentes ===
    public void eliminarCorredor() {
        if (corredores.isEmpty()) { // Si no hay corredores
            JOptionPane.showMessageDialog(null, "No hay corredores para eliminar.");
            return;
        }
 
        // Construye un mensaje con la lista de corredores
        String mensaje = "Seleccione el número del corredor a eliminar:\n";
        for (int i = 0; i < corredores.size(); i++) {
            mensaje += (i + 1) + ". " + corredores.get(i).getNombreCorredor() + "\n";
        }
 
        // Pide al usuario elegir uno
        int opcion = Integer.parseInt(JOptionPane.showInputDialog(mensaje));
 
        // Valida la opción ingresada
        if (opcion >= 1 && opcion <= corredores.size()) {
            Corredor eliminado = corredores.remove(opcion - 1); // Se elimina de la lista
            JOptionPane.showMessageDialog(null, "Se eliminó a " + eliminado.getNombreCorredor());
        } else {
            JOptionPane.showMessageDialog(null, "Opción inválida.");
        }
    }
 
    // === Método para mostrar corredores registrados en el equipo ===
    public void mostrarCorredores() {
        if (corredores.isEmpty()) { // Si no hay corredores
            JOptionPane.showMessageDialog(null, "No hay corredores registrados.");
            return;
        }
 
        // Construye una lista con la info de cada corredor
        String lista = "Corredores del equipo " + nombreEquipo + 
                       " | ID: " + idEquipo + 
                       " | Presupuesto: " + presupuesto + 
                       " | performance: " + performance + "\n";
 
        for (int i = 0; i < corredores.size(); i++) {
            Corredor c = corredores.get(i);
            lista += (i + 1) + ". " + c.getNombreCorredor() +
                     " | ID: " + c.getIdCorredor() +
                     " | Num: " + c.getNumero() +
                     " | Exp: " + c.getExperiencia() +
                     " | Habilidad: " + c.getHabilidad() + "\n";
        }
 
        // Muestra la lista completa en un cuadro de diálogo
        JOptionPane.showMessageDialog(null, lista);
    }
 
    // === Método para asignar un corredor principal al equipo ===
    public void asignarCorredorPrincipal() {
        if (corredores.isEmpty()) { // No se puede asignar si no hay corredores
            JOptionPane.showMessageDialog(null, "No hay corredores para asignar.");
            return;
        }
 
        // Lista a los corredores para que el usuario elija
        String mensaje = "Seleccione el número del corredor principal:\n";
        for (int i = 0; i < corredores.size(); i++) {
            mensaje += (i + 1) + ". " + corredores.get(i).getNombreCorredor() + "\n";
        }
 
        int opcion = Integer.parseInt(JOptionPane.showInputDialog(mensaje));
 
        if (opcion >= 1 && opcion <= corredores.size()) {
            corredorPrincipal = corredores.get(opcion - 1); // Se asigna el corredor principal
            JOptionPane.showMessageDialog(null, corredorPrincipal.getNombreCorredor() + " ahora es el corredor principal.");
        } else {
            JOptionPane.showMessageDialog(null, "Opción inválida.");
        }
    }
 
    // === Métodos Getters (acceso a atributos privados) ===
    public String getNombreEquipo() {
        return nombreEquipo;
    }
 
    public double getPresupuesto() {
        return presupuesto;
    }
 
    public int getPerformance(){
        return performance;
    }
    public String getIdEquipo() {
        return idEquipo;
    }
 
    public ArrayList<Corredor> getCorredores() {
        return corredores;
    }
 
    public Corredor getCorredorPrincipal() {
        return corredorPrincipal;
    }
}
