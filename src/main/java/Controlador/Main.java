
package Controlador;

import Controlador.ControladorPrincipal;
import Controlador.ControladorEficiencia;
import Controlador.ControladorComplejidadNP;
import Modelo.EficienciaAlgoritmicaModelo;
import Modelo.ComplejidadNPModelo;
import Vista.VistaMain;
import Vista.VistaMenu;
import Vista.VistaEficienciaAlgoritmica;
import Vista.VistaComplejidadNP;
import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        FlatLightLaf.setup();

        SwingUtilities.invokeLater(() -> {
            // Vistas
            VistaMain vistaMain = new VistaMain();
            VistaMenu vistaMenu = new VistaMenu();
            VistaEficienciaAlgoritmica vistaEficiencia = new VistaEficienciaAlgoritmica();
            VistaComplejidadNP vistaComplejidadNP = new VistaComplejidadNP();

            // Modelos
            EficienciaAlgoritmicaModelo modeloEficiencia = new EficienciaAlgoritmicaModelo();
            ComplejidadNPModelo modeloNP = new ComplejidadNPModelo();

            // Controladores
            new ControladorPrincipal(vistaMain, vistaMenu, vistaEficiencia, vistaComplejidadNP);
            new ControladorEficiencia(vistaEficiencia, vistaMenu, modeloEficiencia);
            new ControladorComplejidadNP(vistaComplejidadNP, vistaMenu, modeloNP);

            // Iniciar en la ventana de ingreso
            vistaMain.setVisible(true);
        });
    }
}
