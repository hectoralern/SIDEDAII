/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.EficienciaAlgoritmicaModelo;
import Modelo.EficienciaAlgoritmicaModelo.ResultadoEjercicio;
import Vista.VistaEficienciaAlgoritmica;
import Vista.VistaMenu;
import javax.swing.JOptionPane;

public class ControladorEficiencia {
    private final VistaEficienciaAlgoritmica vista;
    private final VistaMenu vistaMenu;
    private final EficienciaAlgoritmicaModelo modelo;

    public ControladorEficiencia(VistaEficienciaAlgoritmica vista, VistaMenu vistaMenu, EficienciaAlgoritmicaModelo modelo) {
        this.vista = vista;
        this.vistaMenu = vistaMenu;
        this.modelo = modelo;
        iniciarEventos();
        actualizarEtiquetaComplejidad();
    }

    private void iniciarEventos() {
        vista.getCmbEjercicio().addActionListener(e -> actualizarEtiquetaComplejidad());

        vista.getBtnEjemplo().addActionListener(e -> {
            vista.getTxtNumeros().setText("24, 87, 13, 95, 42, 87, 6");
        });

        vista.getBtnLimpiar().addActionListener(e -> {
            vista.getTxtNumeros().setText("");
            vista.getTxtResultado().setText("");
        });

        vista.getBtnResolver().addActionListener(e -> resolverSeleccionado());

        vista.getBtnVolver().addActionListener(e -> {
            vista.setVisible(false);
            vistaMenu.setVisible(true);
        });
    }

    private void actualizarEtiquetaComplejidad() {
        int idx = vista.getCmbEjercicio().getSelectedIndex();
        vista.getLblComplejidad().setText(idx == 0 ? "Complejidad: O(n)" : "Complejidad: O(n²)");
    }

    private void resolverSeleccionado() {
        try {
            int[] datos = modelo.parsearArreglo(vista.getTxtNumeros().getText());
            int idx = vista.getCmbEjercicio().getSelectedIndex();

            ResultadoEjercicio res = (idx == 0)
                    ? modelo.buscarMayor(datos)
                    : modelo.buscarDuplicadosCuadratico(datos);

            String salida = "Complejidad asintótica: " + res.complejidad + "\n"
                    + "Operaciones clave contadas: " + res.operaciones + "\n"
                    + "----------------------------------------\n"
                    + res.resumen;

            vista.getTxtResultado().setText(salida);
            // Opcional: también imprimir en consola para depuración
            System.out.println(salida);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(vista,
                    "Ingresa solo números enteros separados por coma o espacio.",
                    "Formato inválido", JOptionPane.WARNING_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(vista,
                    ex.getMessage(),
                    "Datos incompletos", JOptionPane.WARNING_MESSAGE);
        }
    }
}
