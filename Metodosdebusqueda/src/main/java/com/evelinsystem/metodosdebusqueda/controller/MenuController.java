package com.evelinsystem.metodosdebusqueda.controller;

import com.evelinsystem.metodosdebusqueda.clases.busquedasecuencial;
import com.evelinsystem.metodosdebusqueda.clases.busquedabinaria;
import com.evelinsystem.metodosdebusqueda.clases.busquedahash;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.util.ArrayList;
import java.util.Arrays;

public class MenuController {

    // Input fields
    @FXML private TextField txtNumero;
    @FXML private TextField txtBuscar;

    // Range ComboBox
    @FXML private ComboBox<String> cmbRango;

    // Text areas
    @FXML private TextArea txtNumeros;
    @FXML private TextArea txtProcedimiento;
    @FXML private TextArea txtResultado;

    // Information labels
    @FXML private Label lblTiempo;
    @FXML private Label lblCantidad;

    // Store entered numbers
    private ArrayList<Integer> numeros = new ArrayList<>();

    // Store the selected input mode
    private String tipoIngreso = "";

    // Search classes
    private busquedasecuencial secuencial =
            new busquedasecuencial();

    private busquedabinaria binaria =
            new busquedabinaria();

    private busquedahash hash =
            new busquedahash();
    // Initialize ComboBox
    @FXML
    public void initialize() {

        cmbRango.getItems().addAll(
                "Del 1 al 10",
                "Del 1 al 20",
                "Del 1 al 30",
                "Del 1 al 40",
                "Del 1 al 50"
        );
    }
    // Add multiple numbers manually
    @FXML
    private void agregarNumero() {
        // Prevent mixing manual input with range input
        if (tipoIngreso.equals("RANGO")) {

            mostrarError(
                    "Primero elimine los datos del rango para poder ingresar números manualmente."
            );
            return;
        }
        try {

            String texto = txtNumero.getText().trim();
            if (texto.isEmpty()) {

                mostrarError("Ingrese los números.");
                return;
            }
            // Accept commas, spaces and semicolons
            String[] valores = texto.split("[,;\\s]+");

            ArrayList<Integer> nuevosNumeros = new ArrayList<>();
            // Validate all numbers before adding
            for (String valor : valores) {
                nuevosNumeros.add(Integer.parseInt(valor));
            }
            if (numeros.size() + nuevosNumeros.size() > 100) {
                mostrarError(
                        "No se pueden agregar más de 100 números."
                );
                return;
            }
            // Add manual numbers
            numeros.addAll(nuevosNumeros);
            // Set input mode
            tipoIngreso = "MANUAL";

            actualizarNumeros();
            txtNumero.clear();
        } catch (NumberFormatException e) {
            mostrarError(
                    "Ingrese solamente números enteros."
            );
        }
    }
    // Generate numbers using selected range
    @FXML
    private void generarRango() {
        // Prevent mixing range input with manual input
        if (tipoIngreso.equals("MANUAL")) {

            mostrarError(
                    "Primero elimine los datos ingresados"
            );
            return;
        }
        String seleccion = cmbRango.getValue();
        if (seleccion == null) {
            mostrarError("Seleccione un rango.");
            return;
        }
        int fin;
        switch (seleccion) {
            case "Del 1 al 10":
                fin = 10;
                break;
            case "Del 1 al 20":
                fin = 20;
                break;
            case "Del 1 al 30":
                fin = 30;
                break;
            case "Del 1 al 40":
                fin = 40;
                break;
            case "Del 1 al 50":
                fin = 50;
                break;
            default:
                mostrarError(
                        "Seleccione un rango válido."
                );
                return;
        }
        if (numeros.size() + fin > 100) {
            mostrarError(
                    "No se pueden agregar más de 100 números."
            );
            return;
        }
        // Generate numbers from 1 to selected value
        for (int i = 1; i <= fin; i++) {

            numeros.add(i);
        }
        // Set input mode
        tipoIngreso = "RANGO";
        actualizarNumeros();
        cmbRango.getSelectionModel().clearSelection();
    }
    // Update numbers and quantity
    private void actualizarNumeros() {
        txtNumeros.setText(numeros.toString());

        lblCantidad.setText(
                String.valueOf(numeros.size())
        );
    }
    // Sequential search
    @FXML
    private void buscarSecuencial() {

        ejecutarBusqueda(1);
    }
    // Binary search
    @FXML
    private void buscarBinaria() {

        ejecutarBusqueda(2);
    }
    // Hash search
    @FXML
    private void buscarHash() {
        ejecutarBusqueda(3);
    }
    // Execute selected search method
    private void ejecutarBusqueda(int metodo) {
        try {
            if (numeros.isEmpty()) {
                mostrarError(
                        "Primero agregue los números."
                );

                return;
            }
            if (txtBuscar.getText().trim().isEmpty()) {
                mostrarError(
                        "Ingrese el número que desea buscar."
                );
                return;
            }
            int buscado = Integer.parseInt(
                    txtBuscar.getText().trim()
            );
            // Create an array from entered numbers
            int[] arreglo = numeros.stream()
                    .mapToInt(Integer::intValue)
                    .toArray();

            int posicion = -1;

            long inicio;
            long fin;

            txtProcedimiento.clear();
            txtResultado.clear();

            // Sequential search
            if (metodo == 1) {

                inicio = System.nanoTime();

                posicion = secuencial.buscar(
                        arreglo, buscado
                );

                fin = System.nanoTime();

                txtProcedimiento.setText(
                        String.join(
                                "\n",
                                secuencial.getPasos()
                        )
                );
            }

            // Binary search
            else if (metodo == 2) {

                // Sort array before binary search
                Arrays.sort(arreglo);

                inicio = System.nanoTime();

                posicion = binaria.buscar(
                        arreglo, buscado
                );

                fin = System.nanoTime();

                txtProcedimiento.setText(
                        String.join(
                                "\n",
                                binaria.getPasos()
                        )
                );
            }

            // Hash search
            else {

                inicio = System.nanoTime();

                posicion = hash.buscar(
                        arreglo, buscado
                );

                fin = System.nanoTime();

                txtProcedimiento.setText(
                        String.join(
                                "\n",
                                hash.getPasos()
                        )
                );
            }
            // Calculate execution time
            double tiempo = (fin - inicio) / 1_000_000.0;
            lblTiempo.setText(
                    String.format("%.3f ms", tiempo)
            );
            // Display result
            if (posicion != -1) {
                txtResultado.setText(
                        "NÚMERO ENCONTRADO: " + buscado +
                                "\nPOSICIÓN: " + posicion
                );
            } else {
                txtResultado.setText(
                        "EL NÚMERO NO SE ENCUENTRA."
                );
            }
        } catch (NumberFormatException e) {

            mostrarError(
                    "Ingrese solamente números enteros."
            );
        }
    }
    // Clear all fields
    @FXML
    private void limpiar() {
        numeros.clear();
        // Reset input mode
        tipoIngreso = "";
        txtNumero.clear();
        txtBuscar.clear();
        cmbRango.getSelectionModel().clearSelection();
        txtNumeros.clear();
        txtProcedimiento.clear();
        txtResultado.clear();
        lblTiempo.setText("0.000 ms");
        lblCantidad.setText("0");
    }
    // Close application
    @FXML
    private void salir() {
        txtNumero.getScene().getWindow().hide();
    }
    // Show validation messages
    private void mostrarError(String mensaje) {
        Alert alerta = new Alert(
                Alert.AlertType.ERROR
        );
        alerta.setTitle("Validación");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}