
package Vista;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class VistaMain extends JFrame {
    
    private static final String RUTA_LOGO = "/Imagenes/epnlogo.jpg";

    private JTextField txtname;
    private JTextField txtcarrera;
    private JTextField txtmateria;
    private JTextField txtcurso;
    private JButton btningresar;
    private JButton btnsalir;

    public VistaMain() {
        setTitle("Escuela Politécnica Nacional - Ingreso");
        setSize(920, 560);
        setMinimumSize(new Dimension(820, 520));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        add(crearBarraLateral(), BorderLayout.WEST);
        add(crearAreaDerecha(), BorderLayout.CENTER);
    }

    private JPanel crearBarraLateral() {
        JPanel lateral = new JPanel();
        lateral.setBackground(TemaEPN.AZUL_MARINO);
        lateral.setPreferredSize(new Dimension(330, 0));
        lateral.setLayout(new BoxLayout(lateral, BoxLayout.Y_AXIS));
        lateral.setBorder(new EmptyBorder(40, 28, 30, 28));

        JLabel lblLogo = new JLabel(TemaEPN.cargarLogo(RUTA_LOGO, 175, 175));
        lblLogo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblUni = new JLabel("<html><center>ESCUELA POLITÉCNICA<br>NACIONAL</center></html>");
        lblUni.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblUni.setForeground(Color.WHITE);
        lblUni.setHorizontalAlignment(SwingConstants.CENTER);
        lblUni.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Línea divisoria dorada
        JPanel lineaDorada = new JPanel();
        lineaDorada.setBackground(TemaEPN.DORADO);
        lineaDorada.setMaximumSize(new Dimension(190, 3));
        lineaDorada.setPreferredSize(new Dimension(190, 3));
        lineaDorada.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblMateria = new JLabel("<html><center>Estructura de Datos y Algoritmos II<br>Proyecto 2do Bimestre</center></html>");
        lblMateria.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblMateria.setForeground(new Color(220, 230, 245));
        lblMateria.setHorizontalAlignment(SwingConstants.CENTER);
        lblMateria.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblPie = new JLabel("Sistemas de Información");
        lblPie.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblPie.setForeground(new Color(180, 200, 225));
        lblPie.setAlignmentX(Component.CENTER_ALIGNMENT);

        lateral.add(Box.createVerticalGlue());
        lateral.add(lblLogo);
        lateral.add(Box.createRigidArea(new Dimension(0, 24)));
        lateral.add(lblUni);
        lateral.add(Box.createRigidArea(new Dimension(0, 16)));
        lateral.add(lineaDorada);
        lateral.add(Box.createRigidArea(new Dimension(0, 16)));
        lateral.add(lblMateria);
        lateral.add(Box.createVerticalGlue());
        lateral.add(lblPie);

        return lateral;
    }

    private JPanel crearAreaDerecha() {
        JPanel contenedor = new JPanel(new GridBagLayout());
        contenedor.setBackground(TemaEPN.FONDO_CLARO);

        JPanel tarjeta = new JPanel(new GridBagLayout());
        TemaEPN.estiloTarjetaPanel(tarjeta);
        tarjeta.setBorder(new EmptyBorder(32, 38, 32, 38));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        JLabel lblTitulo = new JLabel("INFORMACIÓN DEL ESTUDIANTE");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitulo.setForeground(TemaEPN.AZUL_MARINO);
        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 20, 0);
        tarjeta.add(lblTitulo, gbc);

        txtname = crearCampo(tarjeta, gbc, 1, "Estudiante:", "RAMIREZ HECTOR");
        txtcarrera = crearCampo(tarjeta, gbc, 3, "Carrera:", "SISTEMAS DE INFORMACIÓN");
        txtmateria = crearCampo(tarjeta, gbc, 5, "Materia:", "ESTRUCTURA DE DATOS Y ALGORITMOS 2");
        txtcurso = crearCampo(tarjeta, gbc, 7, "Curso:", "GR2SI");

        // Panel de botones
        JPanel panelBotones = new JPanel(new GridLayout(1, 2, 16, 0));
        panelBotones.setOpaque(false);

        btningresar = new JButton("INGRESAR");
        TemaEPN.estiloBotonPrimario(btningresar);
        btningresar.setPreferredSize(new Dimension(165, 42));

        btnsalir = new JButton("SALIR");
        TemaEPN.estiloBotonSalir(btnsalir);
        btnsalir.setPreferredSize(new Dimension(165, 42));

        panelBotones.add(btningresar);
        panelBotones.add(btnsalir);

        gbc.gridy = 9;
        gbc.insets = new Insets(22, 0, 0, 0);
        tarjeta.add(panelBotones, gbc);

        contenedor.add(tarjeta);
        return contenedor;
    }

    private JTextField crearCampo(JPanel padre, GridBagConstraints gbc, int fila, String etiqueta, String valor) {
        JLabel lbl = new JLabel(etiqueta);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lbl.setForeground(TemaEPN.TEXTO_OSCURO);
        gbc.gridy = fila;
        gbc.insets = new Insets(8, 0, 4, 0);
        padre.add(lbl, gbc);

        JTextField txt = new JTextField(valor);
        txt.setPreferredSize(new Dimension(360, 36));
        TemaEPN.estiloCampoInfo(txt);
        gbc.gridy = fila + 1;
        gbc.insets = new Insets(0, 0, 4, 0);
        padre.add(txt, gbc);

        return txt;
    }

    // Getters para el Controlador (MVC)
    public JButton getBtningresar() { return btningresar; }
    public JButton getBtnsalir() { return btnsalir; }
    public JTextField getTxtname() { return txtname; }
    public JTextField getTxtcarrera() { return txtcarrera; }
    public JTextField getTxtmateria() { return txtmateria; }
    public JTextField getTxtcurso() { return txtcurso; }
}
