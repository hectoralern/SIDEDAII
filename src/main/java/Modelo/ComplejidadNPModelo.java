
package Modelo;

import java.util.Arrays;

public class ComplejidadNPModelo {
    public static class ResultadoVerificacion {
        public final boolean valido;
        public final String complejidad;
        public final String detalle;

        public ResultadoVerificacion(boolean valido, String complejidad, String detalle) {
            this.valido = valido;
            this.complejidad = complejidad;
            this.detalle = detalle;
        }
    }

    public int[] parsearEnteros(String texto) {
        String limpio = texto.trim();
        if (limpio.isEmpty()) {
            throw new IllegalArgumentException("El campo no puede estar vacío.");
        }
        String[] partes = limpio.split("[,\\s]+");
        int[] numeros = new int[partes.length];
        for (int i = 0; i < partes.length; i++) {
            numeros[i] = Integer.parseInt(partes[i].trim());
        }
        return numeros;
    }

    // Ejercicio 1: Verificador Subset-Sum -> O(n)
    public ResultadoVerificacion verificarSubsetSum(int[] entrada, boolean[] certificado, int objetivo) {
        if (entrada == null || entrada.length == 0) {
            throw new IllegalArgumentException("La entrada está vacía.");
        }
        if (certificado == null || entrada.length != certificado.length) {
            throw new IllegalArgumentException("El certificado debe tener la misma cantidad de elementos que la entrada.");
        }

        int suma = 0;
        StringBuilder seleccionados = new StringBuilder();

        for (int i = 0; i < entrada.length; i++) {
            if (certificado[i]) {
                if (seleccionados.length() > 0) {
                    seleccionados.append(" + ");
                }
                seleccionados.append(entrada[i]);
                suma += entrada[i];
            }
        }

        boolean esValido = (suma == objetivo);
        String expr = seleccionados.length() > 0 ? seleccionados.toString() : "(ningún elemento seleccionado)";

        String detalle = "Entrada: " + Arrays.toString(entrada)
                + "\nCertificado: " + Arrays.toString(certificado)
                + "\nObjetivo: " + objetivo
                + "\n----------------------------------------"
                + "\nElementos con true: " + expr
                + "\nSuma obtenida: " + suma + (esValido ? " == " : " != ") + objetivo
                + "\nResultado del verificador: " + esValido;

        return new ResultadoVerificacion(esValido, "O(n)", detalle);
    }

    // Ejercicio 2: Verificador Ruta Hamiltoniana -> O(V)
    public ResultadoVerificacion verificarRutaHamiltoniana(int[][] matriz, int[] ruta) {
        int n = matriz.length;
        StringBuilder log = new StringBuilder();
        log.append("Vértices del grafo (V): ").append(n).append("\n");
        log.append("Ruta propuesta: ").append(Arrays.toString(ruta)).append("\n");
        log.append("----------------------------------------\n");

        // Paso 1: Verificar longitud
        if (ruta.length != n) {
            log.append("[X] Longitud inválida: la ruta tiene ").append(ruta.length)
               .append(" vértices, pero debe visitar exactamente ").append(n).append(".\n");
            log.append("Resultado del verificador: false");
            return new ResultadoVerificacion(false, "O(V)", log.toString());
        }
        log.append("[OK] Longitud correcta (").append(n).append(" vértices).\n");

        // Paso 2: Verificar rango y que no haya vértices repetidos
        boolean[] visitados = new boolean[n];
        for (int v : ruta) {
            if (v < 0 || v >= n) {
                log.append("[X] Vértice fuera de rango: ").append(v)
                   .append(" (válidos: 0 a ").append(n - 1).append(").\n");
                log.append("Resultado del verificador: false");
                return new ResultadoVerificacion(false, "O(V)", log.toString());
            }
            if (visitados[v]) {
                log.append("[X] Vértice repetido encontrado: ").append(v).append(".\n");
                log.append("Resultado del verificador: false");
                return new ResultadoVerificacion(false, "O(V)", log.toString());
            }
            visitados[v] = true;
        }
        log.append("[OK] Todos los vértices son válidos y no se repiten.\n");

        // Paso 3: Verificar aristas consecutivas en la matriz de adyacencia
        for (int i = 0; i < n - 1; i++) {
            int origen = ruta[i];
            int destino = ruta[i + 1];
            if (matriz[origen][destino] != 1) {
                log.append("[X] Sin conexión entre ").append(origen).append(" → ").append(destino)
                   .append(" (matriz[").append(origen).append("][").append(destino).append("] = ")
                   .append(matriz[origen][destino]).append(").\n");
                log.append("Resultado del verificador: false");
                return new ResultadoVerificacion(false, "O(V)", log.toString());
            }
            log.append("[OK] Arista válida: ").append(origen).append(" → ").append(destino).append("\n");
        }

        log.append("----------------------------------------\n");
        log.append("Resultado del verificador: true (ES una ruta hamiltoniana)");
        return new ResultadoVerificacion(true, "O(V)", log.toString());
    }
}
