package com.evelinsystem.metodosdebusqueda.clases;

import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;

public class busquedabinaria {

    // List used to store the steps of the binary search process
    private List<String> pasos = new ArrayList<>();
    public int buscar(int[] numeros, int buscado) {

        // Clear the previous search steps
        pasos.clear();
        // Create a copy of the original array
        int[] arreglo = numeros.clone();
        // Sort the array because binary search requires ordered elements
        Arrays.sort(arreglo);

        // Add the search method title to the steps list
        pasos.add("BUSQUEDA BINARIA");
        // Display the sorted array
        pasos.add("Arreglo ordenado: " + Arrays.toString(arreglo));
        pasos.add("");

        // Define the initial search boundaries
        int inicio = 0;
        int fin = arreglo.length - 1;

        // Initialize the step counter
        int contador = 1;

        // Repeat the search while the search range is valid
        while (inicio <= fin) {
            // Calculate the middle position of the current search range
            int medio = inicio + (fin - inicio) / 2;

            // Record the current iteration information
            pasos.add("PASO " + contador);
            pasos.add("Inicio: " + inicio);
            pasos.add("Fin: " + fin);
            pasos.add("Posicion central: " + medio);
            pasos.add("Valor central: " + arreglo[medio]);

            // Check if the middle element is the number being searched for
            if (arreglo[medio] == buscado) {
                // Record that the number was found
                pasos.add("El numero ha sido encontrado.");
                pasos.add("Posicion: " + medio);

                // Return the position where the number was found
                return medio;
            } else if (buscado < arreglo[medio]) {
                // If the searched number is smaller, continue in the left half
                pasos.add("El numero es menor.");
                pasos.add("Se busca en la mitad izquierda.");

                // Update the upper boundary
                fin = medio - 1;
            } else {
                // If the searched number is greater, continue in the right half
                pasos.add("El numero es mayor.");
                pasos.add("Se busca en la mitad derecha.");
                // Update the lower boundary
                inicio = medio + 1;
            }
            // Add a blank line to separate the search steps
            pasos.add("");
            // Increment the iteration counter
            contador++;
        }
        // Record that the number was not found
        pasos.add("El numero no se encuentra en el arreglo.");
        // Return -1 when the searched number does not exist
        return -1;
    }
    // Return the list containing the search procedure steps
    public List<String> getPasos() {
        return pasos;
    }
}