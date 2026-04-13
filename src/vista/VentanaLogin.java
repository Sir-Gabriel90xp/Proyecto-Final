package vista;

import controlador.ControladorLogin;

import javax.swing.*;
import java.awt.*;

/**
 * VISTA: pantalla de Login del sistema.
 * MVC - Vista: solo maneja la interfaz grafica, no logica de negocio.
 */
public class VentanaLogin extends JFrame {

    private JTextField txtUsuario;
    private JPasswordField txtPassword;
    private JButton btnEntrar;
    private JButton btnRegistrarse;

    public VentanaLogin() {
        initComponents();
        new ControladorLogin(this);
    }

    private void initComponents() {
        setTitle("Sistema de Almacén - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 320);
        setLocationRelativeTo(null);
        setResizable(false);

        // Panel principal con gradiente azul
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
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Titulo
        JLabel lblTitulo = new JLabel("LOGIN", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblTitulo.setForeground(Color.WHITE);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(lblTitulo, gbc);

        // Usuario
        gbc.gridy = 1; gbc.gridwidth = 1;
        JLabel lblUser = new JLabel("Nombre de Usuario:");
        lblUser.setForeground(Color.WHITE);
        lblUser.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        panel.add(lblUser, gbc);

        gbc.gridx = 1;
        txtUsuario = new JTextField(15);
        estilizarCampo(txtUsuario);
        panel.add(txtUsuario, gbc);

        // Password
        gbc.gridx = 0; gbc.gridy = 2;
        JLabel lblPass = new JLabel("Contraseña:");
        lblPass.setForeground(Color.WHITE);
        lblPass.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        panel.add(lblPass, gbc);

        gbc.gridx = 1;
        // REQUISITO: la contraseña se oculta con JPasswordField
        txtPassword = new JPasswordField(15);
        estilizarCampo(txtPassword);
        panel.add(txtPassword, gbc);

        // Boton Entrar
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        btnEntrar = new JButton("Entrar");
        estilizarBoton(btnEntrar, new Color(40, 167, 69));
        panel.add(btnEntrar, gbc);

        // Boton Registrarse
        gbc.gridy = 4;
        btnRegistrarse = new JButton("¿No tienes cuenta? Regístrate");
        btnRegistrarse.setContentAreaFilled(false);
        btnRegistrarse.setBorderPainted(false);
        btnRegistrarse.setForeground(new Color(200, 230, 255));
        btnRegistrarse.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        btnRegistrarse.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        panel.add(btnRegistrarse, gbc);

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

    // ENCAPSULAMIENTO: getters para que el controlador acceda a los componentes
    public JTextField getTxtUsuario()    { return txtUsuario; }
    public JPasswordField getTxtPassword() { return txtPassword; }
    public JButton getBtnEntrar()        { return btnEntrar; }
    public JButton getBtnRegistrarse()   { return btnRegistrarse; }
}
