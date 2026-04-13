package vista;

import modelo.Producto;

import javax.swing.*;
import java.awt.*;

/**
 * VISTA: ventana emergente para crear o editar un producto.
 * Incluye botones Guardar y Eliminar segun el mandato.
 */
public class VentanaFormProducto extends JDialog {

    private JTextField txtNombre, txtMarca, txtCategoria, txtPrecio, txtStock;
    private JButton btnGuardar, btnEliminar, btnCancelar;
    private boolean confirmado = false;
    private boolean eliminar   = false;

    public VentanaFormProducto(Frame parent, Producto producto) {
        super(parent, producto == null ? "Nuevo Producto" : "Editar Producto", true);
        initComponents(producto != null);
        if (producto != null) cargarDatos(producto);
    }

    private void initComponents(boolean esEdicion) {
        setSize(400, 400);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(20, 70, 40));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(7, 6, 7, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        String[] labels = {"Nombre:", "Marca:", "Categoría:", "Precio:", "Cant. Disponible:"};
        JTextField[] campos = {
            txtNombre    = new JTextField(15),
            txtMarca     = new JTextField(15),
            txtCategoria = new JTextField(15),
            txtPrecio    = new JTextField(15),
            txtStock     = new JTextField(15)
        };

        for (int i = 0; i < labels.length; i++) {
            gbc.gridx = 0; gbc.gridy = i; gbc.gridwidth = 1;
            JLabel lbl = new JLabel(labels[i]);
            lbl.setForeground(Color.WHITE);
            lbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            panel.add(lbl, gbc);

            gbc.gridx = 1;
            estilizarCampo(campos[i]);
            panel.add(campos[i], gbc);
        }

        // Botones
        JPanel panelBtns = new JPanel(new FlowLayout());
        panelBtns.setOpaque(false);

        btnGuardar  = crearBoton("Guardar",   new Color(40, 167, 69));
        btnCancelar = crearBoton("Cancelar",  new Color(108, 117, 125));

        btnGuardar.addActionListener(e -> {
            if (validar()) {
                confirmado = true;
                dispose();
            }
        });
        btnCancelar.addActionListener(e -> dispose());
        panelBtns.add(btnGuardar);

        // Boton Eliminar solo aparece en modo edicion
        if (esEdicion) {
            btnEliminar = crearBoton("Eliminar", new Color(220, 53, 69));
            btnEliminar.addActionListener(e -> {
                int r = JOptionPane.showConfirmDialog(this,
                        "¿Eliminar este producto?", "Confirmar", JOptionPane.YES_NO_OPTION);
                if (r == JOptionPane.YES_OPTION) {
                    eliminar = true;
                    dispose();
                }
            });
            panelBtns.add(btnEliminar);
        }
        panelBtns.add(btnCancelar);

        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        panel.add(panelBtns, gbc);

        add(panel);
    }

    private boolean validar() {
        if (txtNombre.getText().trim().isEmpty())    { error("Nombre");    return false; }
        if (txtMarca.getText().trim().isEmpty())     { error("Marca");     return false; }
        if (txtCategoria.getText().trim().isEmpty()) { error("Categoría"); return false; }
        try {
            Double.parseDouble(txtPrecio.getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El Precio debe ser un número.", "Error", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        try {
            Integer.parseInt(txtStock.getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "La Cantidad debe ser un número entero.", "Error", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    private void error(String campo) {
        JOptionPane.showMessageDialog(this, "El campo " + campo + " es obligatorio.",
                "Campo faltante", JOptionPane.WARNING_MESSAGE);
    }

    private void cargarDatos(Producto p) {
        txtNombre.setText(p.getNombre());
        txtMarca.setText(p.getMarca());
        txtCategoria.setText(p.getCategoria());
        txtPrecio.setText(String.valueOf(p.getPrecio()));
        txtStock.setText(String.valueOf(p.getStock()));
    }

    public Producto getProducto() {
        return new Producto(
            txtNombre.getText().trim(),
            txtMarca.getText().trim(),
            txtCategoria.getText().trim(),
            Double.parseDouble(txtPrecio.getText().trim()),
            Integer.parseInt(txtStock.getText().trim())
        );
    }

    private void estilizarCampo(JTextField campo) {
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(70, 170, 100)),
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
    public boolean isEliminar()   { return eliminar; }
}
