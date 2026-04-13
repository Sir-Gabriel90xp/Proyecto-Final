package controlador;

import dao.UsuarioDAO;
import modelo.Usuario;
import vista.VentanaRegistro;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * CONTROLADOR MVC: logica del registro de nuevos usuarios.
 */
public class ControladorRegistro implements ActionListener {

    private VentanaRegistro vista;
    private JFrame          ventanaAnterior;
    private UsuarioDAO      dao;

    public ControladorRegistro(VentanaRegistro vista, JFrame ventanaAnterior) {
        this.vista            = vista;
        this.ventanaAnterior  = ventanaAnterior;
        this.dao              = new UsuarioDAO();

        vista.getBtnRegistrar().addActionListener(this);
        vista.getBtnVolver().addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.getBtnRegistrar()) {
            registrar();
        } else {
            volver();
        }
    }

    private void registrar() {
        // REQUISITO: todos los campos son obligatorios
        String nombre    = vista.getTxtNombre().getText().trim();
        String apellido  = vista.getTxtApellido().getText().trim();
        String userName  = vista.getTxtUserName().getText().trim();
        String telefono  = vista.getTxtTelefono().getText().trim();
        String email     = vista.getTxtEmail().getText().trim();
        String password  = new String(vista.getTxtPassword().getPassword()).trim();
        String confirmar = new String(vista.getTxtConfirmar().getPassword()).trim();

        if (nombre.isEmpty())   { error("Nombre");    return; }
        if (apellido.isEmpty()) { error("Apellido");  return; }
        if (userName.isEmpty()) { error("Nombre de Usuario"); return; }
        if (telefono.isEmpty()) { error("Teléfono");  return; }
        if (email.isEmpty())    { error("Email");     return; }
        if (password.isEmpty()) { error("Contraseña"); return; }
        if (confirmar.isEmpty()){ error("Confirmar Contraseña"); return; }

        // REQUISITO: verificar que las contraseñas coincidan
        if (!password.equals(confirmar)) {
            JOptionPane.showMessageDialog(vista,
                "La contraseña y la confirmación no coinciden.",
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Verificar que el username no este en uso
        if (dao.existeUserName(userName)) {
            JOptionPane.showMessageDialog(vista,
                "El nombre de usuario '" + userName + "' ya está en uso.",
                "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Usuario nuevo = new Usuario(userName, nombre, apellido, telefono, email, password);
        if (dao.insertar(nuevo)) {
            JOptionPane.showMessageDialog(vista,
                "¡Usuario registrado exitosamente! Ahora puedes iniciar sesión.",
                "Éxito", JOptionPane.INFORMATION_MESSAGE);
            volver();
        } else {
            JOptionPane.showMessageDialog(vista,
                "Error al registrar. Intenta nuevamente.",
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void error(String campo) {
        JOptionPane.showMessageDialog(vista,
            "El campo '" + campo + "' es obligatorio.",
            "Campo faltante", JOptionPane.WARNING_MESSAGE);
    }

    private void volver() {
        vista.dispose();
        ventanaAnterior.setVisible(true);
    }
}
