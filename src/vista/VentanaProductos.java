package vista;

import controlador.ControladorProductos;
import modelo.Producto;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * VISTA: pantalla de gestion de productos con tabla y CRUD.
 * MVC - Vista.
 */
public class VentanaProductos extends JFrame {

    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private JButton btnNuevo, btnVolver;

    public VentanaProductos(JFrame ventanaAnterior) {
        initComponents();
        new ControladorProductos(this, ventanaAnterior);
    }

    private void initComponents() {
        setTitle("Gestión de Productos de Almacén");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(820, 500);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(new Color(20, 70, 40));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Titulo
        JLabel lblTitulo = new JLabel("Productos de Almacén");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitulo.setForeground(Color.WHITE);
        panel.add(lblTitulo, BorderLayout.NORTH);

        // Tabla
        String[] columnas = {"ID", "Nombre", "Marca", "Categoría", "Precio", "Cantidad Disponible"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tabla = new JTable(modeloTabla);
        estilizarTabla();

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(70, 170, 100)));
        panel.add(scroll, BorderLayout.CENTER);

        // Botones
        JPanel panelBtns = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        panelBtns.setOpaque(false);

        btnNuevo  = crearBoton("+ Nuevo", new Color(40, 167, 69));
        btnVolver = crearBoton("← Volver", new Color(108, 117, 125));

        panelBtns.add(btnNuevo);
        panelBtns.add(btnVolver);
        panel.add(panelBtns, BorderLayout.SOUTH);

        add(panel);
        setVisible(true);
    }

    private void estilizarTabla() {
        tabla.setRowHeight(28);
        tabla.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabla.setSelectionBackground(new Color(70, 170, 100));
        tabla.setSelectionForeground(Color.WHITE);
        tabla.setGridColor(new Color(180, 220, 190));
        tabla.getTableHeader().setBackground(new Color(20, 100, 50));
        tabla.getTableHeader().setForeground(Color.WHITE);
        tabla.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tabla.getColumnModel().getColumn(0).setMaxWidth(50);
    }

    private JButton crearBoton(String texto, Color color) {
        JButton btn = new JButton(texto);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(7, 16, 7, 16));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    public void cargarProductos(java.util.List<Producto> lista) {
        modeloTabla.setRowCount(0);
        for (Producto p : lista) {
            modeloTabla.addRow(new Object[]{
                p.getId(), p.getNombre(), p.getMarca(),
                p.getCategoria(), "$" + p.getPrecio(), p.getStock()
            });
        }
    }

    public int getIdSeleccionado() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) return -1;
        return (int) modeloTabla.getValueAt(fila, 0);
    }

    public JTable getTabla()      { return tabla; }
    public JButton getBtnNuevo()  { return btnNuevo; }
    public JButton getBtnVolver() { return btnVolver; }
}
