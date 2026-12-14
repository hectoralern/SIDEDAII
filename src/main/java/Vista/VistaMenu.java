/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;


import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class VistaMenu extends JFrame{
    private static final String RUTA_LOGO = "/Imagenes/epnlogo.jpg";

    private JButton btnuno;
    private JButton btndos;
    private JButton btntres;
    private JButton btncuatro;
    private JButton btnCerrarSesion;

    public VistaMenu() {
        setTitle("Escuela Politécnica Nacional - Menú Principal");
        setSize(960, 620);
        setMinimumSize(new Dimension(840, 560));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        add(crearEncabezado(), BorderLayout.NORTH);
        add(crearCuerpoMenu(), BorderLayout.CENTER);
        add(crearPie(), BorderLayout.SOUTH);
    }

    private JPanel crearEncabezado() {
        JPanel header = new JPanel(new BorderLayout(18, 0));
        header.setBackground(TemaEPN.AZUL_MARINO);
        // Franja dorada inferior de 4px
        header.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 4, 0, TemaEPN.DORADO),
                new EmptyBorder(14, 28, 14, 28)
        ));

        JLabel lblLogo = new JLabel(TemaEPN.cargarLogo(RUTA_LOGO, 64, 64));

        JPanel textos = new JPanel();
        textos.setOpaque(false);
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));

        JLabel lblUni = new JLabel("ESCUELA POLITÉCNICA NACIONAL");
        lblUni.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblUni.setForeground(Color.WHITE);

        JLabel lblSub = new JLabel("Estructura de Datos y Algoritmos II — Proyecto 2do Bimestre");
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblSub.setForeground(new Color(220, 230, 245));

        textos.add(lblUni);
        textos.add(Box.createRigidArea(new Dimension(0, 4)));
        textos.add(lblSub);

        header.add(lblLogo, BorderLayout.WEST);
        header.add(textos, BorderLayout.CENTER);

        return header;
    }

    private JPanel crearCuerpoMenu() {
        JPanel cuerpo = new JPanel(new BorderLayout(0, 18));
        cuerpo.setBackground(TemaEPN.FONDO_CLARO);
        cuerpo.setBorder(new EmptyBorder(24, 36, 28, 36));

        JLabel lblTitulo = new JLabel("MENÚ DE TEMAS");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitulo.setForeground(TemaEPN.AZUL_MARINO);

        JPanel grid = new JPanel(new GridLayout(2, 2, 22, 22));
        grid.setOpaque(false);

        btnuno = crearBotonTema(
                "EFICIENCIA ALGORÍTMICA",
                "Tiempo de ejecución y Notación Big-O"
        );
        btndos = crearBotonTema(
                "P - NP - NP_HARD - NP_COMPLETE",
                "Clases de complejidad y reducibilidad"
        );
        btntres = crearBotonTema(
                "ANÁLISIS DE COMPLEJIDAD",
                "Casos óptimo, promedio y peor caso"
        );
        btncuatro = crearBotonTema(
                "GRAFOS",
                "Algoritmos, caminos y árboles"
        );

        grid.add(btnuno);
        grid.add(btndos);
        grid.add(btntres);
        grid.add(btncuatro);

        cuerpo.add(lblTitulo, BorderLayout.NORTH);
        cuerpo.add(grid, BorderLayout.CENTER);

        return cuerpo;
    }

    private JButton crearBotonTema(String titulo, String subtitulo) {
        String html = "<html><center>"
                + "<span style='font-size:14px; font-weight:bold; color:#012952;'>" + titulo + "</span>"
                + "<br><br>"
                + "<span style='font-size:11px; font-weight:normal; color:#5A687A;'>" + subtitulo + "</span>"
                + "</center></html>";
        JButton btn = new JButton(html);
        TemaEPN.estiloTarjetaMenu(btn);
        return btn;
    }

    private JPanel crearPie() {
        JPanel pie = new JPanel(new BorderLayout());
        pie.setBackground(Color.WHITE);
        pie.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(216, 224, 234)),
                new EmptyBorder(10, 28, 10, 28)
        ));

        btnCerrarSesion = new JButton("← Cerrar Sesión");
        TemaEPN.estiloBotonTexto(btnCerrarSesion);

        JLabel lblUsuario = new JLabel("Héctor Ramírez | GR2SI");
        lblUsuario.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblUsuario.setForeground(new Color(90, 104, 122));

        pie.add(btnCerrarSesion, BorderLayout.WEST);
        pie.add(lblUsuario, BorderLayout.EAST);

        return pie;
    }

    // Getters para el Controlador (MVC)
    public JButton getBtnuno() { return btnuno; }
    public JButton getBtndos() { return btndos; }
    public JButton getBtntres() { return btntres; }
    public JButton getBtncuatro() { return btncuatro; }
    public JButton getBtnCerrarSesion() { return btnCerrarSesion; }
}
