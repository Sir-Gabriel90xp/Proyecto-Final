package controlador;

import dao.UsuarioDAO;
import modelo.Usuario;
import vista.VentanaLogin;
import vista.VentanaPrincipal;
import vista.VentanaRegistro;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * CONTROLADOR (MVC): maneja la logica del Login.
 * Recibe eventos de VentanaLogin y coordina con UsuarioDAO.
 *
 * PATRON MVC: separa la logica de negocio de la interfaz grafica.
 */
public class ControladorLogin implements ActionListener {

    private VentanaLogin vista;
    private UsuarioDAO   dao;

    public ControladorLogin(VentanaLogin vista) {
        this.vista = vista;
        this.dao   = new UsuarioDAO();

        // Registrar listeners en los botones de la vista
        vista.getBtnEntrar().addActionListener(this);
        vista.getBtnRegistrarse().addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.getBtnEntrar()) {
            iniciarSesion();
        } else if (e.getSource() == vista.getBtnRegistrarse()) {
            abrirRegistro();
        }
    }

    private void iniciarSesion() {
        String usuario  = vista.getTxtUsuario().getText().trim();
        String password = new String(vista.getTxtPassword().getPassword()).trim();

        // REQUISITO: validar que los campos no esten vacios
        if (usuario.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(vista,
                "Debe ingresar su usuario y contraseña. Si no está registrado debe registrarse.",
                "Campos incompletos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Intentar login contra la base de datos
        Usuario u = dao.login(usuario, password);

        if (u != null) {
            vista.setVisible(false);
            vista.dispose();
            new VentanaPrincipal(u);
        } else {
            JOptionPane.showMessageDialog(vista,
                "Usuario o contraseña incorrectos.",
                "Error de autenticación", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void abrirRegistro() {
        vista.setVisible(false);
        new VentanaRegistro(vista);
    }
}
