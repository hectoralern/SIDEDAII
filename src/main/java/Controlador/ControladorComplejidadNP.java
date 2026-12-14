
package Controlador;

import Modelo.ComplejidadNPModelo;
import Modelo.ComplejidadNPModelo.ResultadoVerificacion;
import Vista.VistaComplejidadNP;
import Vista.VistaMenu;
import java.util.List;
import javax.swing.JCheckBox;
import javax.swing.JOptionPane;
import javax.swing.JTable;

public class ControladorComplejidadNP {
    private final VistaComplejidadNP vista;
    private final VistaMenu vistaMenu;
    private final ComplejidadNPModelo modelo;

    // Grafo 4x4 reutilizable para los ejemplos de Ruta Hamiltoniana
    private static final int[][] MATRIZ_EJEMPLO_4X4 = {
        {0, 1, 1, 0},
        {1, 0, 0, 1},
        {1, 0, 0, 1},
        {0, 1, 1, 0}
    };

    public ControladorComplejidadNP(
            VistaComplejidadNP vista,
            VistaMenu vistaMenu,
            ComplejidadNPModelo modelo) {
        this.vista = vista;
        this.vistaMenu = vistaMenu;
        this.modelo = modelo;
        iniciarEventos();
    }

    private void iniciarEventos() {
        // --- Eventos Subset-Sum ---
        vista.getBtnGenerarCasillas().addActionListener(e -> cargarCasillasDesdeTexto());

        vista.getBtnSubsetValido().addActionListener(e -> {
            vista.getTxtSubsetEntrada().setText("7, 2, 8, 6, 12");
            vista.getTxtSubsetObjetivo().setText("9");
            vista.generarCasillasCertificado(
                    new int[]{7, 2, 8, 6, 12},
                    new boolean[]{true, true, false, false, false}
            );
            vista.getTxtSubsetResultado().setText("");
        });

        vista.getBtnSubsetInvalido().addActionListener(e -> {
            vista.getTxtSubsetEntrada().setText("7, 2, 8, 6, 12");
            vista.getTxtSubsetObjetivo().setText("9");
            vista.generarCasillasCertificado(
                    new int[]{7, 2, 8, 6, 12},
                    new boolean[]{true, false, true, false, false}
            );
            vista.getTxtSubsetResultado().setText("");
        });

        vista.getBtnSubsetLimpiar().addActionListener(e -> {
            vista.getTxtSubsetEntrada().setText("");
            vista.getTxtSubsetObjetivo().setText("");
            vista.limpiarCasillasCertificado();
            vista.getTxtSubsetResultado().setText("");
        });

        vista.getBtnSubsetVerificar().addActionListener(e -> resolverSubsetSum());

        // --- Eventos Ruta Hamiltoniana ---
        vista.getBtnAplicarTamano().addActionListener(e -> {
            int n = (Integer) vista.getSpnVertices().getValue();
            vista.configurarMatriz(n, null);
            vista.getTxtHamResultado().setText("");
        });

        vista.getBtnHamValido().addActionListener(e -> {
            vista.getSpnVertices().setValue(4);
            vista.configurarMatriz(4, MATRIZ_EJEMPLO_4X4);
            vista.getTxtHamRuta().setText("0, 1, 3, 2");
            vista.getTxtHamResultado().setText("");
        });

        vista.getBtnHamSinConexion().addActionListener(e -> {
            vista.getSpnVertices().setValue(4);
            vista.configurarMatriz(4, MATRIZ_EJEMPLO_4X4);
            vista.getTxtHamRuta().setText("0, 3, 1, 2");
            vista.getTxtHamResultado().setText("");
        });

        vista.getBtnHamRepetido().addActionListener(e -> {
            vista.getSpnVertices().setValue(4);
            vista.configurarMatriz(4, MATRIZ_EJEMPLO_4X4);
            vista.getTxtHamRuta().setText("0, 1, 3, 1");
            vista.getTxtHamResultado().setText("");
        });

        vista.getBtnHamLimpiar().addActionListener(e -> {
            int n = (Integer) vista.getSpnVertices().getValue();
            vista.configurarMatriz(n, null);
            vista.getTxtHamRuta().setText("");
            vista.getTxtHamResultado().setText("");
        });

        vista.getBtnHamVerificar().addActionListener(e -> resolverHamiltoniana());

        // --- Volver al Menú ---
        vista.getBtnVolver().addActionListener(e -> {
            vista.setVisible(false);
            vistaMenu.setVisible(true);
        });
    }

    private void cargarCasillasDesdeTexto() {
        try {
            int[] numeros = modelo.parsearEnteros(vista.getTxtSubsetEntrada().getText());
            vista.generarCasillasCertificado(numeros, null);
        } catch (NumberFormatException ex) {
            mostrarAviso("Ingresa solo números enteros separados por coma o espacio.");
        } catch (IllegalArgumentException ex) {
            mostrarAviso(ex.getMessage());
        }
    }

    private void resolverSubsetSum() {
        try {
            int[] entrada = modelo.parsearEnteros(vista.getTxtSubsetEntrada().getText());
            List<JCheckBox> casillas = vista.getCheckboxesCertificado();

            if (casillas.size() != entrada.length) {
                mostrarAviso("Pulsa primero 'Cargar casillas' para sincronizar el certificado con los números ingresados.");
                return;
            }

            boolean[] certificado = new boolean[casillas.size()];
            for (int i = 0; i < casillas.size(); i++) {
                certificado[i] = casillas.get(i).isSelected();
            }

            int objetivo = Integer.parseInt(vista.getTxtSubsetObjetivo().getText().trim());
            ResultadoVerificacion res = modelo.verificarSubsetSum(entrada, certificado, objetivo);
            vista.getTxtSubsetResultado().setText(res.detalle);

        } catch (NumberFormatException ex) {
            mostrarAviso("Verifica que la entrada y el objetivo sean números enteros válidos.");
        } catch (IllegalArgumentException ex) {
            mostrarAviso(ex.getMessage());
        }
    }

    private void resolverHamiltoniana() {
        try {
            JTable tabla = vista.getTblMatriz();
            if (tabla.isEditing()) {
                tabla.getCellEditor().stopCellEditing();
            }

            int n = tabla.getRowCount();
            int[][] matriz = new int[n][n];

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    Object valor = tabla.getValueAt(i, j + 1);
                    int num = Integer.parseInt(valor == null ? "0" : valor.toString().trim());
                    if (num != 0 && num != 1) {
                        mostrarAviso("La matriz de adyacencia solo debe contener 0 o 1 (revisa fila " + i + ", columna " + j + ").");
                        return;
                    }
                    matriz[i][j] = num;
                }
            }

            int[] ruta = modelo.parsearEnteros(vista.getTxtHamRuta().getText());
            ResultadoVerificacion res = modelo.verificarRutaHamiltoniana(matriz, ruta);
            vista.getTxtHamResultado().setText(res.detalle);

        } catch (NumberFormatException ex) {
            mostrarAviso("Verifica que la matriz tenga solo 0/1 y la ruta sean números enteros separados por coma.");
        } catch (IllegalArgumentException ex) {
            mostrarAviso(ex.getMessage());
        }
    }

    private void mostrarAviso(String mensaje) {
        JOptionPane.showMessageDialog(vista, mensaje, "Dato inválido", JOptionPane.WARNING_MESSAGE);
    }
}
