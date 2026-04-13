package vista;

import controlador.ControladorRegistro;

import javax.swing.*;
import java.awt.*;

/**
 * VISTA: pantalla de Registro de nuevos usuarios.
 * MVC - Vista: solo interfaz grafica.
 */
public class VentanaRegistro extends JFrame {

    private JTextField txtNombre, txtApellido, txtUserName, txtTelefono, txtEmail;
    private JPasswordField txtPassword, txtConfirmar;
    private JButton btnRegistrar, btnVolver;

    public VentanaRegistro(JFrame ventanaAnterior) {
        initComponents();
        new ControladorRegistro(this, ventanaAnterior);
    }

    private void initComponents() {
        setTitle("Registro de Usuario");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(450, 520);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setPaint(new GradientPaint(0, 0, new Color(30, 60, 120),
                        0, getHeight(), new Color(70, 130, 200)));
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 10, 6, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Titulo
        JLabel lblTitulo = new JLabel("REGISTRO", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitulo.setForeground(Color.WHITE);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(lblTitulo, gbc);

        // Campos
        String[] labels = {"Nombre:", "Apellido:", "Nombre de Usuario:", "Teléfono:", "Email:"};
        JTextField[] campos = {
            txtNombre    = new JTextField(15),
            txtApellido  = new JTextField(15),
            txtUserName  = new JTextField(15),
            txtTelefono  = new JTextField(15),
            txtEmail     = new JTextField(15)
        };

        for (int i = 0; i < labels.length; i++) {
            gbc.gridx = 0; gbc.gridy = i + 1; gbc.gridwidth = 1;
            JLabel lbl = new JLabel(labels[i]);
            lbl.setForeground(Color.WHITE);
            lbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            panel.add(lbl, gbc);

            gbc.gridx = 1;
            estilizarCampo(campos[i]);
            panel.add(campos[i], gbc);
        }

        // Contraseña (oculta)
        gbc.gridx = 0; gbc.gridy = 6; gbc.gridwidth = 1;
        JLabel lblPass = new JLabel("Contraseña:");
        lblPass.setForeground(Color.WHITE);
        lblPass.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        panel.add(lblPass, gbc);

        gbc.gridx = 1;
        txtPassword = new JPasswordField(15);
        estilizarCampo(txtPassword);
        panel.add(txtPassword, gbc);

        // Confirmar contraseña
        gbc.gridx = 0; gbc.gridy = 7;
        JLabel lblConf = new JLabel("Confirmar Contraseña:");
        lblConf.setForeground(Color.WHITE);
        lblConf.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        panel.add(lblConf, gbc);

        gbc.gridx = 1;
        txtConfirmar = new JPasswordField(15);
        estilizarCampo(txtConfirmar);
        panel.add(txtConfirmar, gbc);

        // Botones
        gbc.gridx = 0; gbc.gridy = 8; gbc.gridwidth = 2;
        btnRegistrar = new JButton("Registrar");
        estilizarBoton(btnRegistrar, new Color(40, 167, 69));
        panel.add(btnRegistrar, gbc);

        gbc.gridy = 9;
        btnVolver = new JButton("← Volver al Login");
        btnVolver.setContentAreaFilled(false);
        btnVolver.setBorderPainted(false);
        btnVolver.setForeground(new Color(200, 230, 255));
        btnVolver.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        btnVolver.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        panel.add(btnVolver, gbc);

        add(panel);
        setVisible(true);
    }

    private void estilizarCampo(JTextField campo) {
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(100, 160, 220), 1),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)));
    }

    private void estilizarBoton(JButton btn, Color color) {
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    // ENCAPSULAMIENTO: getters para el controlador
    public JTextField getTxtNombre()    { return txtNombre; }
    public JTextField getTxtApellido()  { return txtApellido; }
    public JTextField getTxtUserName()  { return txtUserName; }
    public JTextField getTxtTelefono()  { return txtTelefono; }
    public JTextField getTxtEmail()     { return txtEmail; }
    public JPasswordField getTxtPassword()  { return txtPassword; }
    public JPasswordField getTxtConfirmar() { return txtConfirmar; }
    public JButton getBtnRegistrar()    { return btnRegistrar; }
    public JButton getBtnVolver()       { return btnVolver; }
}
