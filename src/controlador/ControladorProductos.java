package controlador;

import dao.ProductoDAO;
import modelo.Producto;
import vista.VentanaFormProducto;
import vista.VentanaProductos;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * CONTROLADOR MVC: logica de gestion de productos (CRUD).
 * POLIMORFISMO: usa IDAO<Producto> a traves de ProductoDAO para las operaciones.
 */
public class ControladorProductos implements ActionListener {

    private VentanaProductos vista;
    private JFrame           ventanaAnterior;
    private ProductoDAO      dao;

    public ControladorProductos(VentanaProductos vista, JFrame ventanaAnterior) {
        this.vista           = vista;
        this.ventanaAnterior = ventanaAnterior;
        this.dao             = new ProductoDAO();

        vista.getBtnNuevo().addActionListener(this);
        vista.getBtnVolver().addActionListener(this);

        // REQUISITO: al hacer clic en un producto de la lista se muestra el formulario
        vista.getTabla().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 1) {
                    editarProducto();
                }
            }
        });

        cargar();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.getBtnNuevo()) {
            nuevoProducto();
        } else {
            vista.dispose();
        }
    }

    private void cargar() {
        vista.cargarProductos(dao.obtenerTodos());
    }

    private void nuevoProducto() {
        // Usamos null como parent para evitar problemas de modal en Mac
        VentanaFormProducto form = new VentanaFormProducto(null, null);
        form.setVisible(true);
        if (form.isConfirmado()) {
            Producto p = form.getProducto();
            if (dao.insertar(p)) {
                JOptionPane.showMessageDialog(vista, "Producto creado exitosamente.");
                cargar();
            } else {
                JOptionPane.showMessageDialog(vista,
                    "Error al guardar en la base de datos.\nRevisa la consola para más detalles.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void editarProducto() {
        int id = vista.getIdSeleccionado();
        if (id < 0) return;

        Producto p = dao.buscarPorId(id);
        // Usamos null como parent para evitar problemas de modal en Mac
        VentanaFormProducto form = new VentanaFormProducto(null, p);
        form.setVisible(true);

        if (form.isEliminar()) {
            if (dao.eliminar(id)) {
                JOptionPane.showMessageDialog(vista, "Producto eliminado.");
                cargar();
            }
        } else if (form.isConfirmado()) {
            Producto actualizado = form.getProducto();
            actualizado.setId(id);
            if (dao.actualizar(actualizado)) {
                JOptionPane.showMessageDialog(vista, "Producto actualizado.");
                cargar();
            }
        }
    }
}
