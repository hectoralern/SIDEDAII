
package Vista;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class VistaComplejidadNP extends JFrame{
    // Controles Subset-Sum
    private JTextField txtSubsetEntrada;
    private JTextField txtSubsetObjetivo;
    private JButton btnGenerarCasillas;
    private JPanel panelCheckboxes;
    private final List<JCheckBox> checkboxesCertificado = new ArrayList<>();
    private JButton btnSubsetValido;
    private JButton btnSubsetInvalido;
    private JButton btnSubsetLimpiar;
    private JButton btnSubsetVerificar;
    private JTextArea txtSubsetResultado;

    // Controles Ruta Hamiltoniana
    private JSpinner spnVertices;
    private JButton btnAplicarTamano;
    private JButton btnHamValido;
    private JButton btnHamSinConexion;
    private JButton btnHamRepetido;
    private JTable tblMatriz;
    private JTextField txtHamRuta;
    private JButton btnHamLimpiar;
    private JButton btnHamVerificar;
    private JTextArea txtHamResultado;

    // Pie
    private JButton btnVolver;

    public VistaComplejidadNP() {
        setTitle("P - NP - NP-Hard - NP-Complete — EDA II");
        setSize(980, 660);
        setMinimumSize(new Dimension(880, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        add(crearEncabezado(), BorderLayout.NORTH);
        add(crearPestanas(), BorderLayout.CENTER);
        add(crearPie(), BorderLayout.SOUTH);

        // Inicializa matriz 4x4 por defecto
        configurarMatriz(4, null);
    }

    private JPanel crearEncabezado() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(TemaEPN.AZUL_MARINO);
        header.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 4, 0, TemaEPN.DORADO),
                new EmptyBorder(14, 28, 14, 28)
        ));

        JLabel lblTitulo = new JLabel("P - NP - NP_HARD - NP_COMPLETE");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitulo.setForeground(Color.WHITE);

        JLabel lblSub = new JLabel("Verificadores en tiempo polinomial para problemas NP-Completos");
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

    private JTabbedPane crearPestanas() {
        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("Segoe UI", Font.BOLD, 14));
        tabs.addTab("1. Verificador Subset-Sum", crearPanelSubsetSum());
        tabs.addTab("2. Verificador Ruta Hamiltoniana", crearPanelHamiltoniana());
        return tabs;
    }

    private JPanel crearPanelSubsetSum() {
        JPanel contenedor = new JPanel(new BorderLayout(0, 14));
        contenedor.setBackground(TemaEPN.FONDO_CLARO);
        contenedor.setBorder(new EmptyBorder(18, 24, 18, 24));

        // Tarjeta de entrada y certificado
        JPanel cardEntrada = new JPanel(new GridBagLayout());
        TemaEPN.estiloTarjetaPanel(cardEntrada);
        cardEntrada.setBorder(new EmptyBorder(16, 20, 16, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblEnt = new JLabel("Entrada (números):");
        lblEnt.setFont(new Font("Segoe UI", Font.BOLD, 13));
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        cardEntrada.add(lblEnt, gbc);

        txtSubsetEntrada = new JTextField();
        txtSubsetEntrada.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtSubsetEntrada.setToolTipText("Ejemplo: 7, 2, 8, 6, 12");
        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 1.0;
        cardEntrada.add(txtSubsetEntrada, gbc);

        btnGenerarCasillas = new JButton("Cargar casillas");
        btnGenerarCasillas.setFont(new Font("Segoe UI", Font.BOLD, 13));
        gbc.gridx = 2; gbc.gridy = 0; gbc.weightx = 0;
        cardEntrada.add(btnGenerarCasillas, gbc);

        JLabel lblObj = new JLabel("Objetivo:");
        lblObj.setFont(new Font("Segoe UI", Font.BOLD, 13));
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        cardEntrada.add(lblObj, gbc);

        txtSubsetObjetivo = new JTextField();
        txtSubsetObjetivo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridx = 1; gbc.gridy = 1; gbc.weightx = 1.0;
        cardEntrada.add(txtSubsetObjetivo, gbc);

        JPanel panelEjemplos = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        panelEjemplos.setOpaque(false);
        btnSubsetValido = new JButton("Ejemplo Válido");
        btnSubsetInvalido = new JButton("Ejemplo Inválido");
        panelEjemplos.add(btnSubsetValido);
        panelEjemplos.add(btnSubsetInvalido);
        gbc.gridx = 2; gbc.gridy = 1; gbc.weightx = 0;
        cardEntrada.add(panelEjemplos, gbc);

        JLabel lblCert = new JLabel("Certificado (marca los elementos = true):");
        lblCert.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblCert.setForeground(TemaEPN.AZUL_MARINO);
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 3;
        cardEntrada.add(lblCert, gbc);

        panelCheckboxes = new JPanel(new FlowLayout(FlowLayout.LEFT, 14, 8));
        panelCheckboxes.setBackground(new Color(248, 250, 252));
        panelCheckboxes.setBorder(BorderFactory.createLineBorder(new Color(216, 224, 234)));
        panelCheckboxes.add(new JLabel("Ingresa los números y pulsa 'Cargar casillas' o usa un ejemplo."));
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 3;
        cardEntrada.add(panelCheckboxes, gbc);

        JPanel acciones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 4));
        acciones.setOpaque(false);
        btnSubsetLimpiar = new JButton("Limpiar");
        btnSubsetVerificar = new JButton("Verificar Subset-Sum");
        TemaEPN.estiloBotonPrimario(btnSubsetVerificar);
        acciones.add(btnSubsetLimpiar);
        acciones.add(btnSubsetVerificar);

        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 3;
        cardEntrada.add(acciones, gbc);

        // Tarjeta de resultado
        JPanel cardSalida = new JPanel(new BorderLayout(0, 8));
        TemaEPN.estiloTarjetaPanel(cardSalida);
        cardSalida.setBorder(new EmptyBorder(14, 20, 14, 20));

        JLabel lblOut = new JLabel("Resultado de Verificación (Complejidad: O(n))");
        lblOut.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblOut.setForeground(TemaEPN.AZUL_MARINO);

        txtSubsetResultado = crearAreaResultado();

        cardSalida.add(lblOut, BorderLayout.NORTH);
        cardSalida.add(new JScrollPane(txtSubsetResultado), BorderLayout.CENTER);

        contenedor.add(cardEntrada, BorderLayout.NORTH);
        contenedor.add(cardSalida, BorderLayout.CENTER);
        return contenedor;
    }

    private JPanel crearPanelHamiltoniana() {
        JPanel contenedor = new JPanel(new BorderLayout(0, 14));
        contenedor.setBackground(TemaEPN.FONDO_CLARO);
        contenedor.setBorder(new EmptyBorder(18, 24, 18, 24));

        // Barra superior de configuración y ejemplos
        JPanel barraTop = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
        TemaEPN.estiloTarjetaPanel(barraTop);
        barraTop.setBorder(new EmptyBorder(8, 14, 8, 14));

        JLabel lblV = new JLabel("Vértices (N×N):");
        lblV.setFont(new Font("Segoe UI", Font.BOLD, 13));
        spnVertices = new JSpinner(new SpinnerNumberModel(4, 3, 8, 1));
        btnAplicarTamano = new JButton("Aplicar tamaño");

        btnHamValido = new JButton("Ejemplo Válido");
        btnHamSinConexion = new JButton("Inválido (Sin conexión)");
        btnHamRepetido = new JButton("Inválido (Repetido)");

        barraTop.add(lblV);
        barraTop.add(spnVertices);
        barraTop.add(btnAplicarTamano);
        barraTop.add(Box.createHorizontalStrut(14));
        barraTop.add(btnHamValido);
        barraTop.add(btnHamSinConexion);
        barraTop.add(btnHamRepetido);

        // Centro dividido: Matriz a la izquierda, Ruta y Resultado a la derecha
        JPanel centro = new JPanel(new GridLayout(1, 2, 16, 0));
        centro.setOpaque(false);

        // Izquierda: Matriz de adyacencia
        JPanel cardMatriz = new JPanel(new BorderLayout(0, 8));
        TemaEPN.estiloTarjetaPanel(cardMatriz);
        cardMatriz.setBorder(new EmptyBorder(14, 16, 14, 16));

        JLabel lblMat = new JLabel("Matriz de Adyacencia (0 = sin conexión, 1 = conexión)");
        lblMat.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblMat.setForeground(TemaEPN.AZUL_MARINO);

        tblMatriz = new JTable();
        tblMatriz.setRowHeight(32);
        tblMatriz.setFont(new Font("Consolas", Font.BOLD, 14));
        tblMatriz.getTableHeader().setReorderingAllowed(false);

        cardMatriz.add(lblMat, BorderLayout.NORTH);
        cardMatriz.add(new JScrollPane(tblMatriz), BorderLayout.CENTER);

        // Derecha: Certificado/Ruta + Resultado
        JPanel cardDerecha = new JPanel(new BorderLayout(0, 12));
        TemaEPN.estiloTarjetaPanel(cardDerecha);
        cardDerecha.setBorder(new EmptyBorder(14, 16, 14, 16));

        JPanel panelRuta = new JPanel(new BorderLayout(8, 8));
        panelRuta.setOpaque(false);

        JLabel lblRuta = new JLabel("Certificado / Ruta (vértices separados por coma):");
        lblRuta.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblRuta.setForeground(TemaEPN.AZUL_MARINO);

        txtHamRuta = new JTextField();
        txtHamRuta.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtHamRuta.setToolTipText("Ejemplo: 0, 1, 3, 2");

        JPanel botonesHam = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        botonesHam.setOpaque(false);
        btnHamLimpiar = new JButton("Limpiar");
        btnHamVerificar = new JButton("Verificar Ruta");
        TemaEPN.estiloBotonPrimario(btnHamVerificar);
        botonesHam.add(btnHamLimpiar);
        botonesHam.add(btnHamVerificar);

        panelRuta.add(lblRuta, BorderLayout.NORTH);
        panelRuta.add(txtHamRuta, BorderLayout.CENTER);
        panelRuta.add(botonesHam, BorderLayout.SOUTH);

        txtHamResultado = crearAreaResultado();

        cardDerecha.add(panelRuta, BorderLayout.NORTH);
        cardDerecha.add(new JScrollPane(txtHamResultado), BorderLayout.CENTER);

        centro.add(cardMatriz);
        centro.add(cardDerecha);

        contenedor.add(barraTop, BorderLayout.NORTH);
        contenedor.add(centro, BorderLayout.CENTER);
        return contenedor;
    }

    private JTextArea crearAreaResultado() {
        JTextArea area = new JTextArea(7, 36);
        area.setEditable(false);
        area.setFont(new Font("Consolas", Font.PLAIN, 13));
        area.setBackground(new Color(248, 250, 252));
        area.setForeground(TemaEPN.TEXTO_OSCURO);
        area.setBorder(new EmptyBorder(10, 12, 10, 12));
        return area;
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

    // Helper visual: genera las casillas de certificado para Subset-Sum
    public void generarCasillasCertificado(int[] numeros, boolean[] seleccionInicial) {
        panelCheckboxes.removeAll();
        checkboxesCertificado.clear();

        for (int i = 0; i < numeros.length; i++) {
            boolean marcado = (seleccionInicial != null && i < seleccionInicial.length) && seleccionInicial[i];
            JCheckBox chk = new JCheckBox(String.valueOf(numeros[i]), marcado);
            chk.setFont(new Font("Segoe UI", Font.BOLD, 14));
            chk.setOpaque(false);
            checkboxesCertificado.add(chk);
            panelCheckboxes.add(chk);
        }

        panelCheckboxes.revalidate();
        panelCheckboxes.repaint();
    }

    public void limpiarCasillasCertificado() {
        panelCheckboxes.removeAll();
        checkboxesCertificado.clear();
        panelCheckboxes.add(new JLabel("Ingresa los números y pulsa 'Cargar casillas' o usa un ejemplo."));
        panelCheckboxes.revalidate();
        panelCheckboxes.repaint();
    }

    // Helper visual: configura la tabla N×N con encabezados 0..N-1
    public void configurarMatriz(int n, int[][] datosIniciales) {
        String[] columnas = new String[n + 1];
        columnas[0] = "V";
        for (int i = 0; i < n; i++) {
            columnas[i + 1] = String.valueOf(i);
        }

        DefaultTableModel model = new DefaultTableModel(columnas, n) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column > 0; // La primera columna solo muestra el índice de fila
            }
        };

        for (int i = 0; i < n; i++) {
            model.setValueAt("V" + i, i, 0);
            for (int j = 0; j < n; j++) {
                int val = (datosIniciales != null && i < datosIniciales.length && j < datosIniciales[i].length)
                        ? datosIniciales[i][j] : 0;
                model.setValueAt(val, i, j + 1);
            }
        }

        tblMatriz.setModel(model);

        DefaultTableCellRenderer centrado = new DefaultTableCellRenderer();
        centrado.setHorizontalAlignment(SwingConstants.CENTER);
        for (int c = 0; c < tblMatriz.getColumnCount(); c++) {
            tblMatriz.getColumnModel().getColumn(c).setCellRenderer(centrado);
        }
    }

    // Getters para el Controlador (MVC)
    public JTextField getTxtSubsetEntrada() { return txtSubsetEntrada; }
    public JTextField getTxtSubsetObjetivo() { return txtSubsetObjetivo; }
    public JButton getBtnGenerarCasillas() { return btnGenerarCasillas; }
    public List<JCheckBox> getCheckboxesCertificado() { return checkboxesCertificado; }
    public JButton getBtnSubsetValido() { return btnSubsetValido; }
    public JButton getBtnSubsetInvalido() { return btnSubsetInvalido; }
    public JButton getBtnSubsetLimpiar() { return btnSubsetLimpiar; }
    public JButton getBtnSubsetVerificar() { return btnSubsetVerificar; }
    public JTextArea getTxtSubsetResultado() { return txtSubsetResultado; }

    public JSpinner getSpnVertices() { return spnVertices; }
    public JButton getBtnAplicarTamano() { return btnAplicarTamano; }
    public JButton getBtnHamValido() { return btnHamValido; }
    public JButton getBtnHamSinConexion() { return btnHamSinConexion; }
    public JButton getBtnHamRepetido() { return btnHamRepetido; }
    public JTable getTblMatriz() { return tblMatriz; }
    public JTextField getTxtHamRuta() { return txtHamRuta; }
    public JButton getBtnHamLimpiar() { return btnHamLimpiar; }
    public JButton getBtnHamVerificar() { return btnHamVerificar; }
    public JTextArea getTxtHamResultado() { return txtHamResultado; }

    public JButton getBtnVolver() { return btnVolver; }
}
