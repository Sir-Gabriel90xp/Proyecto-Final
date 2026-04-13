package vista;

import modelo.Usuario;

import javax.swing.*;
import java.awt.*;

/**
 * VISTA: ventana de dialogo para crear o editar un usuario.
 * Reutilizable para ambos casos (nuevo usuario y actualizacion).
 */
public class VentanaFormUsuario extends JDialog {

    private JTextField txtNombre, txtApellido, txtUserName, txtTelefono, txtEmail;
    private JPasswordField txtPassword;
    private JButton btnGuardar, btnCancelar;
    private boolean confirmado = false;

    public VentanaFormUsuario(Frame parent, Usuario usuario) {
        super(parent, usuario == null ? "Nuevo Usuario" : "Editar Usuario", true);
        initComponents();
        if (usuario != null) cargarDatos(usuario);
    }

    private void initComponents() {
        setSize(400, 400);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(25, 55, 110));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        String[] labels = {"Nombre:", "Apellido:", "Usuario:", "Teléfono:", "Email:", "Contraseña:"};
        JTextField[] campos = {
            txtNombre   = new JTextField(15),
            txtApellido = new JTextField(15),
            txtUserName = new JTextField(15),
            txtTelefono = new JTextField(15),
            txtEmail    = new JTextField(15)
        };
        txtPassword = new JPasswordField(15);

        for (int i = 0; i < labels.length; i++) {
            gbc.gridx = 0; gbc.gridy = i; gbc.gridwidth = 1;
            JLabel lbl = new JLabel(labels[i]);
            lbl.setForeground(Color.WHITE);
            lbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            panel.add(lbl, gbc);

            gbc.gridx = 1;
            JTextField campo = (i < 5) ? campos[i] : txtPassword;
            estilizarCampo(campo);
            panel.add(campo, gbc);
        }

        // Botones
        JPanel panelBtns = new JPanel(new FlowLayout());
        panelBtns.setOpaque(false);

        btnGuardar  = crearBoton("💾 Guardar",  new Color(40, 167, 69));
        btnCancelar = crearBoton("✕ Cancelar", new Color(220, 53, 69));

        btnGuardar.addActionListener(e -> {
            if (validar()) {
                confirmado = true;
                dispose();
            }
        });
        btnCancelar.addActionListener(e -> dispose());

        panelBtns.add(btnGuardar);
        panelBtns.add(btnCancelar);

        gbc.gridx = 0; gbc.gridy = 6; gbc.gridwidth = 2;
        panel.add(panelBtns, gbc);

        add(panel);
    }

    private boolean validar() {
        if (txtNombre.getText().trim().isEmpty()) {
            mostrarError("El campo Nombre es obligatorio."); return false; }
        if (txtApellido.getText().trim().isEmpty()) {
            mostrarError("El campo Apellido es obligatorio."); return false; }
        if (txtUserName.getText().trim().isEmpty()) {
            mostrarError("El campo Usuario es obligatorio."); return false; }
        if (txtTelefono.getText().trim().isEmpty()) {
            mostrarError("El campo Teléfono es obligatorio."); return false; }
        if (txtEmail.getText().trim().isEmpty()) {
            mostrarError("El campo Email es obligatorio."); return false; }
        if (new String(txtPassword.getPassword()).trim().isEmpty()) {
            mostrarError("El campo Contraseña es obligatorio."); return false; }
        return true;
    }

    private void mostrarError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Campo faltante", JOptionPane.WARNING_MESSAGE);
    }

    private void cargarDatos(Usuario u) {
        txtNombre.setText(u.getNombre());
        txtApellido.setText(u.getApellido());
        txtUserName.setText(u.getUserName());
        txtTelefono.setText(u.getTelefono());
        txtEmail.setText(u.getEmail());
        txtPassword.setText(u.getPassword());
    }

    public Usuario getUsuario() {
        return new Usuario(
            txtUserName.getText().trim(),
            txtNombre.getText().trim(),
            txtApellido.getText().trim(),
            txtTelefono.getText().trim(),
            txtEmail.getText().trim(),
            new String(txtPassword.getPassword()).trim()
        );
    }

    private void estilizarCampo(JTextField campo) {
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(100, 160, 220)),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)));
    }

    private JButton crearBoton(String texto, Color color) {
        JButton btn = new JButton(texto);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(7, 14, 7, 14));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    public boolean isConfirmado() { return confirmado; }
}
