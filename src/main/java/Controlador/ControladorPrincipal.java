/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Vista.VistaMain;
import Vista.VistaMenu;
import Vista.VistaEficienciaAlgoritmica;
import Vista.VistaComplejidadNP;

public class ControladorPrincipal {
    private final VistaMain vistaMain;
    private final VistaMenu vistaMenu;
    private final VistaEficienciaAlgoritmica vistaEficiencia;
    private final VistaComplejidadNP vistaComplejidadNP;

    public ControladorPrincipal(VistaMain vistaMain, VistaMenu vistaMenu, VistaEficienciaAlgoritmica vistaEficiencia, VistaComplejidadNP vistaComplejidadNP) {
        this.vistaMain = vistaMain;
        this.vistaMenu = vistaMenu;
        this.vistaEficiencia = vistaEficiencia;
        this.vistaComplejidadNP = vistaComplejidadNP;
        iniciarEventos();
    }

    private void iniciarEventos() {
        vistaMain.getBtningresar().addActionListener(e -> {
            vistaMain.setVisible(false);
            vistaMenu.setVisible(true);
        });

        vistaMain.getBtnsalir().addActionListener(e -> System.exit(0));

        vistaMenu.getBtnCerrarSesion().addActionListener(e -> {
            vistaMenu.setVisible(false);
            vistaMain.setVisible(true);
        });
        
        // Tema 1: Eficiencia Algorítmica
        vistaMenu.getBtnuno().addActionListener(e -> {
            vistaMenu.setVisible(false);
            vistaEficiencia.setVisible(true);
        });
        
        // Tema 2: P - NP - NP_HARD - NP_COMPLETE
        vistaMenu.getBtndos().addActionListener(e -> {
            vistaMenu.setVisible(false);
            vistaComplejidadNP.setVisible(true);
        });
    }
}
