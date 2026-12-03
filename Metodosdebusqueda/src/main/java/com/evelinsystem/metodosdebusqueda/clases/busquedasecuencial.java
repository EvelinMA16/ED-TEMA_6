package com.evelinsystem.metodosdebusqueda.clases;

import java.util.List;
import java.util.ArrayList;

public class busquedasecuencial {

    // List used to store the steps of the sequential search process
    private List<String> pasos = new ArrayList<>();

    public int buscar(int[] numeros, int buscado) {
        // Clear the previous search steps
        pasos.clear();
        // Add the search method title
        pasos.add("BUSQUEDA SECUENCIAL");
        // Traverse the array from the first element to the last
        for (int i = 0; i < numeros.length; i++) {
            // Record the current search step
            pasos.add("Paso " + (i + 1));
            pasos.add("Posicion actual: " + i);
            pasos.add("Valor encontrado en la posicion: " + numeros[i]);
            // Check if the current element matches the searched number
            if (numeros[i] == buscado) {
                // Record that the searched number was found
                pasos.add("El numero coincide con el buscado.");
                pasos.add("Busqueda finalizada.");
                // Return the position where the number was found
                return i;

            } else {
                // Record that the current element does not match
                pasos.add("No coincide. Continuamos buscando.");
            }
            // Add a blank line to separate the search steps
            pasos.add("");
        }
        // Record that the number was not found in the array
        pasos.add("El numero no se encuentra en el arreglo.");

        // Return -1 when the searched number does not exist
        return -1;
    }
    // Return the list containing the search procedure steps
    public List<String> getPasos() {
        return pasos;
    }
}