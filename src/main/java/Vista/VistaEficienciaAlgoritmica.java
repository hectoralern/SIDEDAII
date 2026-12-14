/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class VistaEficienciaAlgoritmica extends JFrame {
    private JComboBox<String> cmbEjercicio;
    private JTextField txtNumeros;
    private JButton btnEjemplo;
    private JButton btnResolver;
    private JButton btnLimpiar;
    private JButton btnVolver;
    private JTextArea txtResultado;
    private JLabel lblComplejidad;

    public VistaEficienciaAlgoritmica() {
        setTitle("Eficiencia Algorítmica - EDA II");
        setSize(920, 600);
        setMinimumSize(new Dimension(820, 540));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        add(crearEncabezado(), BorderLayout.NORTH);
        add(crearContenido(), BorderLayout.CENTER);
        add(crearPie(), BorderLayout.SOUTH);
    }

    private JPanel crearEncabezado() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(TemaEPN.AZUL_MARINO);
        header.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 4, 0, TemaEPN.DORADO),
                new EmptyBorder(14, 28, 14, 28)
        ));

        JLabel lblTitulo = new JLabel("EFICIENCIA ALGORÍTMICA");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitulo.setForeground(Color.WHITE);

        JLabel lblSub = new JLabel("Ingresa los números separados por coma o espacio y evalúa su ejecución");
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblSub.setForeground(new Color(220, 230, 245));

        JPanel textos = new JPanel();
        textos.setOpaque(false);
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));
        textos.add(lblTitulo);
        textos.add(Box.createRigidArea(new Dimension(0, 3)));
        textos.add(lblSub);

        header.add(textos, BorderLayout.CENTER);
        return header;
    }

    private JPanel crearContenido() {
        JPanel panel = new JPanel(new BorderLayout(0, 16));
        panel.setBackground(TemaEPN.FONDO_CLARO);
        panel.setBorder(new EmptyBorder(20, 28, 20, 28));

        // Tarjeta de entrada
        JPanel cardEntrada = new JPanel(new GridBagLayout());
        TemaEPN.estiloTarjetaPanel(cardEntrada);
        cardEntrada.setBorder(new EmptyBorder(18, 22, 18, 22));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblSel = new JLabel("Ejercicio:");
        lblSel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblSel.setForeground(TemaEPN.TEXTO_OSCURO);
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        cardEntrada.add(lblSel, gbc);

        cmbEjercicio = new JComboBox<>(new String[]{
            "1. Buscar número mayor — O(n)",
            "2. Buscar duplicados (doble bucle) — O(n²)"
        });
        cmbEjercicio.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 1.0;
        cardEntrada.add(cmbEjercicio, gbc);

        lblComplejidad = new JLabel("Complejidad: O(n)");
        lblComplejidad.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblComplejidad.setForeground(TemaEPN.AZUL_MARINO);
        gbc.gridx = 2; gbc.gridy = 0; gbc.weightx = 0;
        cardEntrada.add(lblComplejidad, gbc);

        JLabel lblNum = new JLabel("Números:");
        lblNum.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblNum.setForeground(TemaEPN.TEXTO_OSCURO);
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        cardEntrada.add(lblNum, gbc);

        txtNumeros = new JTextField();
        txtNumeros.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtNumeros.setToolTipText("Ejemplo: 15, 42, 8, 99, 23");
        gbc.gridx = 1; gbc.gridy = 1; gbc.weightx = 1.0;
        cardEntrada.add(txtNumeros, gbc);

        btnEjemplo = new JButton("Cargar ejemplo");
        btnEjemplo.setFont(new Font("Segoe UI", Font.BOLD, 13));
        gbc.gridx = 2; gbc.gridy = 1; gbc.weightx = 0;
        cardEntrada.add(btnEjemplo, gbc);

        // Botones de acción
        JPanel acciones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 4));
        acciones.setOpaque(false);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setFont(new Font("Segoe UI", Font.BOLD, 13));

        btnResolver = new JButton("Resolver Ejercicio");
        TemaEPN.estiloBotonPrimario(btnResolver);

        acciones.add(btnLimpiar);
        acciones.add(btnResolver);

        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 3;
        cardEntrada.add(acciones, gbc);

        // Tarjeta de salida
        JPanel cardSalida = new JPanel(new BorderLayout(0, 8));
        TemaEPN.estiloTarjetaPanel(cardSalida);
        cardSalida.setBorder(new EmptyBorder(16, 22, 16, 22));

        JLabel lblOut = new JLabel("Resultado y Análisis");
        lblOut.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lblOut.setForeground(TemaEPN.AZUL_MARINO);

        txtResultado = new JTextArea(7, 40);
        txtResultado.setEditable(false);
        txtResultado.setFont(new Font("Consolas", Font.PLAIN, 14));
        txtResultado.setBackground(new Color(248, 250, 252));
        txtResultado.setForeground(TemaEPN.TEXTO_OSCURO);
        txtResultado.setBorder(new EmptyBorder(10, 12, 10, 12));

        cardSalida.add(lblOut, BorderLayout.NORTH);
        cardSalida.add(new JScrollPane(txtResultado), BorderLayout.CENTER);

        panel.add(cardEntrada, BorderLayout.NORTH);
        panel.add(cardSalida, BorderLayout.CENTER);

        return panel;
    }

    private JPanel crearPie() {
        JPanel pie = new JPanel(new BorderLayout());
        pie.setBackground(Color.WHITE);
        pie.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(216, 224, 234)),
                new EmptyBorder(10, 28, 10, 28)
        ));

        btnVolver = new JButton("← Volver al Menú");
        TemaEPN.estiloBotonTexto(btnVolver);
        pie.add(btnVolver, BorderLayout.WEST);

        return pie;
    }

    public JComboBox<String> getCmbEjercicio() { return cmbEjercicio; }
    public JTextField getTxtNumeros() { return txtNumeros; }
    public JButton getBtnEjemplo() { return btnEjemplo; }
    public JButton getBtnResolver() { return btnResolver; }
    public JButton getBtnLimpiar() { return btnLimpiar; }
    public JButton getBtnVolver() { return btnVolver; }
    public JTextArea getTxtResultado() { return txtResultado; }
    public JLabel getLblComplejidad() { return lblComplejidad; }
}
