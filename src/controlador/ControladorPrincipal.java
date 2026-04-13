package controlador;

import modelo.Usuario;
import vista.VentanaLogin;
import vista.VentanaPrincipal;
import vista.VentanaProductos;
import vista.VentanaUsuarios;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * CONTROLADOR MVC: logica de la pantalla principal.
 * Maneja navegacion entre modulos y cierre de sesion.
 */
public class ControladorPrincipal implements ActionListener {

    private VentanaPrincipal vista;
    private Usuario usuarioActual;

    public ControladorPrincipal(VentanaPrincipal vista, Usuario usuarioActual) {
        this.vista         = vista;
        this.usuarioActual = usuarioActual;

        vista.getBtnUsuarios().addActionListener(this);
        vista.getBtnProductos().addActionListener(this);
        vista.getBtnCerrarSesion().addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.getBtnUsuarios()) {
            new VentanaUsuarios(vista);
        } else if (e.getSource() == vista.getBtnProductos()) {
            new VentanaProductos(vista);
        } else {
            cerrarSesion();
        }
    }

    private void cerrarSesion() {
        // REQUISITO: al cerrar sesion se vuelve a mostrar el login
        vista.dispose();
        new VentanaLogin();
    }
}
