package vista;

import controlador.ControladorPrincipal;
import modelo.Usuario;

import javax.swing.*;
import java.awt.*;

/**
 * VISTA: pantalla principal del sistema tras iniciar sesion.
 * Muestra dos botones: Gestion de Usuarios y Gestion de Productos.
 * MVC - Vista: solo interfaz grafica.
 */
public class VentanaPrincipal extends JFrame {

    private JButton btnUsuarios;
    private JButton btnProductos;
    private JButton btnCerrarSesion;
    private JLabel  lblBienvenida;

    public VentanaPrincipal(Usuario usuarioActual) {
        initComponents(usuarioActual);
        new ControladorPrincipal(this, usuarioActual);
    }

    private void initComponents(Usuario usuario) {
        setTitle("Sistema de Almacén - Panel Principal");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 380);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setPaint(new GradientPaint(0, 0, new Color(15, 40, 90),
                        getWidth(), getHeight(), new Color(50, 100, 170)));
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };

        // Panel superior - bienvenida y cerrar sesion
        JPanel panelTop = new JPanel(new BorderLayout());
        panelTop.setOpaque(false);
        panelTop.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));

        lblBienvenida = new JLabel("Bienvenido, " + usuario.getNombre() + " " + usuario.getApellido());
        lblBienvenida.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblBienvenida.setForeground(Color.WHITE);

        btnCerrarSesion = new JButton("Cerrar Sesión");
        btnCerrarSesion.setBackground(new Color(200, 50, 50));
        btnCerrarSesion.setForeground(Color.WHITE);
        btnCerrarSesion.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnCerrarSesion.setFocusPainted(false);
        btnCerrarSesion.setBorder(BorderFactory.createEmptyBorder(6, 14, 6, 14));
        btnCerrarSesion.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        panelTop.add(lblBienvenida, BorderLayout.WEST);
        panelTop.add(btnCerrarSesion, BorderLayout.EAST);

        // Panel centro - botones principales
        JPanel panelCentro = new JPanel(new GridLayout(1, 2, 30, 0));
        panelCentro.setOpaque(false);
        panelCentro.setBorder(BorderFactory.createEmptyBorder(30, 60, 50, 60));

        btnUsuarios  = crearBotonMenu("👤", "Usuarios",  new Color(41, 128, 185));
        btnProductos = crearBotonMenu("📦", "Productos", new Color(39, 174, 96));

        panelCentro.add(btnUsuarios);
        panelCentro.add(btnProductos);

        panel.add(panelTop, BorderLayout.NORTH);
        panel.add(panelCentro, BorderLayout.CENTER);

        add(panel);
        setVisible(true);
    }

    private JButton crearBotonMenu(String icono, String texto, Color color) {
        JButton btn = new JButton("<html><center><font size='5'>" + icono +
                "</font><br><br><b>" + texto + "</b></center></html>");
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setOpaque(true);

        // Efecto hover
        Color hoverColor = color.darker();
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) { btn.setBackground(hoverColor); }
            public void mouseExited(java.awt.event.MouseEvent e)  { btn.setBackground(color); }
        });

        return btn;
    }

    // ENCAPSULAMIENTO: getters para el controlador
    public JButton getBtnUsuarios()     { return btnUsuarios; }
    public JButton getBtnProductos()    { return btnProductos; }
    public JButton getBtnCerrarSesion() { return btnCerrarSesion; }
}
