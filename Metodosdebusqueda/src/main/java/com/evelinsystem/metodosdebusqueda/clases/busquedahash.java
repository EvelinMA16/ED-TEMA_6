package com.evelinsystem.metodosdebusqueda.clases;

import java.util.List;
import java.util.ArrayList;

public class busquedahash {

    // List used to store the steps of the hash search process
    private List<String> pasos = new ArrayList<>();
    // Define the size of the hash table
    private final int TAMAÑO = 10;
    public int buscar(int[] numeros, int buscado) {

        // Clear the previous search steps
        pasos.clear();
        // Create the hash table and the array to track occupied positions
        int[] tabla = new int[TAMAÑO];
        boolean[] ocupado = new boolean[TAMAÑO];
        // Add the search method title
        pasos.add("BUSQUEDA POR FUNCIONES HASH");

        // Display the hash table size and hash function
        pasos.add("Tamano de tabla: " + TAMAÑO);
        pasos.add("Funcion HASH: h(x) = x mod 10");
        pasos.add("");
        // Insert the numbers into the hash table
        for (int numero : numeros) {
            // Calculate the hash position using the modulo operation
            int posicion = Math.floorMod(numero, TAMAÑO);

            // Record the number being inserted and its hash calculation
            pasos.add("Insertando numero: " + numero);
            pasos.add("Calculo HASH: " + numero + " mod 10 = " + posicion);
            // Initialize the collision attempt counter
            int intentos = 0;
            // Handle collisions using linear probing
            while (ocupado[posicion] && intentos < TAMAÑO) {
                // Record the collision at the current position
                pasos.add("Colision en posicion: " + posicion);
                // Move to the next position in the hash table
                posicion = (posicion + 1) % TAMAÑO;
                // Increment the collision attempt counter
                intentos++;
            }
            // Check if the hash table is full
            if (intentos == TAMAÑO) {
                pasos.add("La tabla esta llena.");
                return -1;
            }

            // Store the number in the available position
            tabla[posicion] = numero;
            ocupado[posicion] = true;

            // Record the position where the number was stored
            pasos.add("Numero guardado en posicion: " + posicion);
            pasos.add("");
        }
        // Start searching for the requested number
        pasos.add("INICIANDO BUSQUEDA");
        pasos.add("Numero buscado: " + buscado);

        // Calculate the initial hash position of the searched number
        int posicion = Math.floorMod(buscado, TAMAÑO);

        // Check the hash table positions until the number is found or the search ends
        for (int i = 0; i < TAMAÑO; i++) {

            // Record the current position being checked
            pasos.add("Revisando posicion: " + posicion);
            // Check if the current position is empty
            if (!ocupado[posicion]) {
                // Record that the number was not found because the position is empty
                pasos.add("Posicion vacia. Numero no encontrado.");
                return -1;
            }
            // Check if the current value matches the searched number
            if (tabla[posicion] == buscado) {
                // Record that the number was found
                pasos.add("Numero encontrado.");
                pasos.add("Posicion HASH: " + posicion);
                // Return the hash position where the number was found
                return posicion;
            }
            // Record that the current value does not match the searched number
            pasos.add("No coincide. Continuando busqueda.");
            // Move to the next position using linear probing
            posicion = (posicion + 1) % TAMAÑO;
        }
        // Record that the number was not found in the hash table
        pasos.add("Numero no encontrado.");
        // Return -1 when the searched number does not exist
        return -1;
    }
    // Return the list containing the search procedure steps
    public List<String> getPasos() {
        return pasos;
    }
}