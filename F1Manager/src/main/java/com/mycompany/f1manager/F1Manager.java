package com.mycompany.f1manager; // Define el paquete donde está la clase
 
import javax.swing.JOptionPane;  // Para interacción con ventanas emergentes
import java.util.ArrayList;      // Para manejar listas dinámicas de objetos
 
/*
Contenido obligatorio según el proyecto:
- Registro de equipos con validaciones y límites.
- Registro de corredores con validaciones y asociación al equipo.
- Generación automática de IDs.
- Asignación de corredor principal.
- Interacción completa con JOptionPane.
*/
 
public class F1Manager {
    // Lista global que guarda todos los números de corredores ya usados
    static ArrayList<Integer> numerosUsados = new ArrayList<>();
 
    // === Método principal que inicia la aplicación ===
    public static void main(String[] args) {
        JOptionPane.showMessageDialog(null, "¡Bienvenido/a a F1 Manager!"); // Mensaje de bienvenida
        ArrayList<Equipos> listaEquipos = new ArrayList<>(); // Lista que guarda los equipos registrados
        String opcion; // Variable para capturar la opción del menú
        // === Menú principal en bucle ===
        do {
            // Muestra el menú y pide al usuario una opción
            opcion = JOptionPane.showInputDialog(
                "---------| F1 MANAGER |----------\n" +
                "=== MENÚ INTERACTIVO ===\n" +
                "1. Registrar nuevo equipo\n" +
                "2. Agregar corredor a un equipo\n" +
                "3. Ver todos los equipos y corredores\n" +
                "4. Asignar corredor principal\n" +
                "5. Eliminar corredor de un equipo\n" +
                "6. Simulación de carrera\n" +
                "7. Generar reporte CSV\n" +
                "8. Salir\n\n"+
                "Seleccione una opción:"
            );
 
            if (opcion == null) break; // Si el usuario cancela, se sale del programa
            // === Selección de opciones del menú ===
            switch (opcion) {
                case "1": // Registrar un nuevo equipo
                    if (listaEquipos.size() >= 10) { // Máximo de 10 equipos
                        JOptionPane.showMessageDialog(null, "Ya hay 10 equipos registrados.");
                    } else {
                        Equipos nuevo = new Equipos(); // Crea un nuevo equipo con validaciones
                        listaEquipos.add(nuevo);       // Lo agrega a la lista
                        JOptionPane.showMessageDialog(null, "Equipo registrado correctamente.");
                    }
                    break;
 
                case "2": // Agregar corredor a un equipo
                    if (listaEquipos.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "No hay equipos registrados.");
                        break;
                    }
                    Equipos equipo2 = seleccionarEquipo(listaEquipos); // Se elige un equipo
                    if (equipo2 != null) equipo2.agregarCorredor(numerosUsados); // Se agrega el corredor
                    break;
 
                case "3": // Mostrar todos los equipos y corredores
                    if (listaEquipos.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "No hay equipos registrados.");
                        break;
                    }
                    for (Equipos eq : listaEquipos) { // Recorre cada equipo
                        eq.mostrarCorredores(); // Muestra sus corredores
                    }
                    break;
 
                case "4": // Asignar corredor principal
                    if (listaEquipos.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "No hay equipos registrados.");
                        break;
                    }
                    Equipos equipo4 = seleccionarEquipo(listaEquipos);
                    if (equipo4 != null) equipo4.asignarCorredorPrincipal();
                    break;
 
                case "5": // Eliminar un corredor de un equipo
                    if (listaEquipos.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "No hay equipos registrados.");
                        break;
                    }
                    Equipos equipo5 = seleccionarEquipo(listaEquipos);
                    if (equipo5 != null) equipo5.eliminarCorredor();
                    break;
 
                case "6": // Iniciar simulación de carrera
                    SimulacionCarrera.iniciarCarrera(listaEquipos); 
                    break;
                case "7": // Generar reportes en CSV
                    ReporteCSV.exportarEquiposCSV(listaEquipos, "equipos.csv"); // Exporta equipos
                    ReporteCSV.exportarCorredoresCSV(listaEquipos, "corredores.csv"); // Exporta corredores
                    break;
 
                case "8": // Salir del programa
                    JOptionPane.showMessageDialog(null, "Gracias por usar F1 Manager.");
                    break;
 
                default: // En caso de opción inválida
                    JOptionPane.showMessageDialog(null, "Opción inválida. Intente nuevamente.");
            }
 
        } while (!"8".equals(opcion)); // El ciclo se repite hasta que el usuario elija salir
    }
 
    // === Método auxiliar para seleccionar un equipo ===
    public static Equipos seleccionarEquipo(ArrayList<Equipos> lista) {
        // Muestra un listado numerado de los equipos disponibles
        String mensaje = "Seleccione un equipo:\n";
        for (int i = 0; i < lista.size(); i++) {
            mensaje += (i + 1) + ". " + lista.get(i).getNombreEquipo() + "\n";
        }
 
        // Pide al usuario seleccionar un equipo
        String selecEquipo = JOptionPane.showInputDialog(mensaje);
        if (selecEquipo == null || !selecEquipo.matches("\\d+")) return null; // Si cancela o no es número válido
 
        int indice = Integer.parseInt(selecEquipo) - 1; // Convierte la opción en índice
        if (indice < 0 || indice >= lista.size()) { // Valida que el índice exista
            JOptionPane.showMessageDialog(null, "Índice inválido.");
            return null;
        }
 
        return lista.get(indice); // Retorna el equipo seleccionado
    }
}