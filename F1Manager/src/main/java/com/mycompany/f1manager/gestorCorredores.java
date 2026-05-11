/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.f1manager;

/**
 *
 * @author andrey
 */
import java.util.ArrayList; // Importa la clase ArrayList para manejar listas dinámicas

public class gestorCorredores { // Clase encargada de gestionar los números de los corredores

    private static ArrayList<Integer> numerosUsados = new ArrayList<>(); // Lista estática que guarda los números ya registrados

    // === Método que valida si un número ya está registrado ===
    public static boolean numeroYaRegistrado(int numero) { 
        return numerosUsados.contains(numero); // Devuelve true si el número ya existe en la lista
    }

    // === Método que registra un nuevo número en la lista ===
    public static void registrarNumero(int numero) { 
        numerosUsados.add(numero); // Agrega el número recibido a la lista de números usados
    }
}
