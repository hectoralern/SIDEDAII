/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

import com.formdev.flatlaf.FlatClientProperties;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.Image;
import java.net.URL;
import javax.swing.ImageIcon;

public class TemaEPN {
    public static final Color AZUL_MARINO = new Color(1, 41, 82);
    public static final Color DORADO = new Color(238, 182, 43);
    public static final Color FONDO_CLARO = new Color(244, 246, 249);
    public static final Color BLANCO = Color.WHITE;
    public static final Color TEXTO_OSCURO = new Color(26, 35, 50);

    public static final Font FUENTE_TITULO = new Font("Segoe UI", Font.BOLD, 24);
    public static final Font FUENTE_SUBTITULO = new Font("Segoe UI", Font.PLAIN, 15);
    public static final Font FUENTE_BOTON = new Font("Segoe UI", Font.BOLD, 15);

    // Botón principal (Ingresar)
    public static void estiloBotonPrimario(JButton btn) {
        btn.setFont(FUENTE_BOTON);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.putClientProperty(FlatClientProperties.STYLE,
                "arc: 14;"
                + "background: #012952;"
                + "foreground: #FFFFFF;"
                + "hoverBackground: #0B3D73;"
                + "pressedBackground: #001B38;"
                + "borderWidth: 0;"
                + "focusWidth: 0;");
    }

    // Botón salir / cancelar
    public static void estiloBotonSalir(JButton btn) {
        btn.setFont(FUENTE_BOTON);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.putClientProperty(FlatClientProperties.STYLE,
                "arc: 14;"
                + "background: #B92B2B;"
                + "foreground: #FFFFFF;"
                + "hoverBackground: #D13B3B;"
                + "borderWidth: 0;"
                + "focusWidth: 0;");
    }

    // Botones tipo tarjeta para el Menú de temas
    public static void estiloTarjetaMenu(JButton btn) {
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.putClientProperty(FlatClientProperties.STYLE,
                "arc: 20;"
                + "background: #FFFFFF;"
                + "foreground: #012952;"
                + "hoverBackground: #EDF2F8;"
                + "borderColor: #D8E0EA;"
                + "hoverBorderColor: #EEB62B;"
                + "borderWidth: 2;"
                + "focusWidth: 0;");
    }

    // Panel tipo tarjeta blanca con esquinas redondeadas
    public static void estiloTarjetaPanel(JPanel panel) {
        panel.putClientProperty(FlatClientProperties.STYLE,
                "arc: 20;"
                + "background: #FFFFFF;");
    }

    // Campos de solo lectura limpios
    public static void estiloCampoInfo(JTextField txt) {
        txt.setEditable(false);
        txt.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txt.putClientProperty(FlatClientProperties.STYLE,
                "arc: 10;"
                + "background: #F8FAFC;"
                + "foreground: #1A2332;"
                + "borderColor: #D8E0EA;"
                + "margin: 6, 12, 6, 12;");
    }
    public static ImageIcon cargarLogo(String ruta, int ancho, int alto) {
    URL url = TemaEPN.class.getResource(ruta);
    if (url == null) return null;
    Image img = new ImageIcon(url).getImage().getScaledInstance(ancho, alto, Image.SCALE_SMOOTH);
    return new ImageIcon(img);
}

    public static void estiloBotonTexto(JButton btn) {
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.putClientProperty(FlatClientProperties.STYLE,
            "background: #FFFFFF;"
            + "foreground: #012952;"
            + "hoverBackground: #EDF2F8;"
            + "borderWidth: 0;"
            + "focusWidth: 0;");
    }
}
