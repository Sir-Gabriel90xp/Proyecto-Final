package controlador;

import dao.UsuarioDAO;
import modelo.Usuario;
import vista.VentanaFormUsuario;
import vista.VentanaUsuarios;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * CONTROLADOR MVC: logica de gestion de usuarios (CRUD).
 */
public class ControladorUsuarios implements ActionListener {

    private VentanaUsuarios vista;
    private JFrame          ventanaAnterior;
    private UsuarioDAO      dao;

    public ControladorUsuarios(VentanaUsuarios vista, JFrame ventanaAnterior) {
        this.vista           = vista;
        this.ventanaAnterior = ventanaAnterior;
        this.dao             = new UsuarioDAO();

        vista.getBtnNuevo().addActionListener(this);
        vista.getBtnActualizar().addActionListener(this);
        vista.getBtnEliminar().addActionListener(this);
        vista.getBtnVolver().addActionListener(this);

        cargar();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.getBtnNuevo()) {
            nuevoUsuario();
        } else if (e.getSource() == vista.getBtnActualizar()) {
            actualizarUsuario();
        } else if (e.getSource() == vista.getBtnEliminar()) {
            eliminarUsuario();
        } else {
            volver();
        }
    }

    private void cargar() {
        vista.cargarUsuarios(dao.obtenerTodos());
    }

    private void nuevoUsuario() {
        VentanaFormUsuario form = new VentanaFormUsuario(vista, null);
        form.setVisible(true);
        if (form.isConfirmado()) {
            Usuario nuevo = form.getUsuario();
            if (dao.existeUserName(nuevo.getUserName())) {
                JOptionPane.showMessageDialog(vista,
                    "El nombre de usuario ya existe.", "Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (dao.insertar(nuevo)) {
                JOptionPane.showMessageDialog(vista, "Usuario creado exitosamente.");
                cargar(); // REQUISITO: actualizar lista automaticamente
            }
        }
    }

    private void actualizarUsuario() {
        int id = vista.getIdSeleccionado();
        if (id < 0) {
            JOptionPane.showMessageDialog(vista,
                "Selecciona un usuario de la lista.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Usuario u = dao.buscarPorId(id);
        VentanaFormUsuario form = new VentanaFormUsuario(vista, u);
        form.setVisible(true);
        if (form.isConfirmado()) {
            Usuario actualizado = form.getUsuario();
            actualizado.setId(id);
            if (dao.actualizar(actualizado)) {
                JOptionPane.showMessageDialog(vista, "Usuario actualizado.");
                cargar(); // REQUISITO: cambios reflejados automaticamente
            }
        }
    }

    private void eliminarUsuario() {
        int id = vista.getIdSeleccionado();
        if (id < 0) {
            JOptionPane.showMessageDialog(vista,
                "Selecciona un usuario de la lista.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int conf = JOptionPane.showConfirmDialog(vista,
            "¿Eliminar este usuario?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (conf == JOptionPane.YES_OPTION) {
            if (dao.eliminar(id)) {
                JOptionPane.showMessageDialog(vista, "Usuario eliminado.");
                cargar(); // REQUISITO: actualizar lista automaticamente
            }
        }
    }

    private void volver() {
        vista.dispose();
    }
}
