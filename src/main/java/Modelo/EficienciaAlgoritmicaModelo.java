/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.util.Arrays;

public class EficienciaAlgoritmicaModelo {
    public static class ResultadoEjercicio {
        public final String resumen;
        public final int operaciones;
        public final String complejidad;

        public ResultadoEjercicio(String resumen, int operaciones, String complejidad) {
            this.resumen = resumen;
            this.operaciones = operaciones;
            this.complejidad = complejidad;
        }
    }

    // Convierte texto tipo "12, 45, 7, 89, 23" en int[]
    public int[] parsearArreglo(String texto) throws NumberFormatException {
        String limpio = texto.trim();
        if (limpio.isEmpty()) {
            throw new IllegalArgumentException("Ingresa al menos un número.");
        }
        String[] partes = limpio.split("[,\\s]+");
        int[] numeros = new int[partes.length];
        for (int i = 0; i < partes.length; i++) {
            numeros[i] = Integer.parseInt(partes[i].trim());
        }
        return numeros;
    }

    // Ejercicio 1: Buscar número mayor -> O(n)
    public ResultadoEjercicio buscarMayor(int[] arreglo) {
        if (arreglo == null || arreglo.length == 0) {
            throw new IllegalArgumentException("El arreglo está vacío.");
        }
        int mayor = arreglo[0];
        int indiceMayor = 0;
        int iteraciones = 0;

        for (int i = 1; i < arreglo.length; i++) {
            iteraciones++;
            if (arreglo[i] > mayor) {
                mayor = arreglo[i];
                indiceMayor = i;
            }
        }

        String detalle = "Arreglo: " + Arrays.toString(arreglo)
                + "\nNúmero mayor: " + mayor + " (índice " + indiceMayor + ")"
                + "\nComparaciones realizadas: " + iteraciones + " (n - 1)";
        return new ResultadoEjercicio(detalle, iteraciones, "O(n)");
    }

    // Ejercicio 2: Detectar duplicados con doble bucle -> O(n^2)
    public ResultadoEjercicio buscarDuplicadosCuadratico(int[] arreglo) {
        if (arreglo == null || arreglo.length == 0) {
            throw new IllegalArgumentException("El arreglo está vacío.");
        }
        int iteraciones = 0;
        boolean hayDuplicado = false;
        int valorRepetido = 0;

        for (int i = 0; i < arreglo.length; i++) {
            for (int j = i + 1; j < arreglo.length; j++) {
                iteraciones++;
                if (arreglo[i] == arreglo[j]) {
                    hayDuplicado = true;
                    valorRepetido = arreglo[i];
                }
            }
        }

        String estado = hayDuplicado
                ? "Sí hay duplicados (ej. " + valorRepetido + ")"
                : "No hay elementos duplicados";
        String detalle = "Arreglo: " + Arrays.toString(arreglo)
                + "\nResultado: " + estado
                + "\nPares comparados: " + iteraciones;
        return new ResultadoEjercicio(detalle, iteraciones, "O(n²)");
    }
}
