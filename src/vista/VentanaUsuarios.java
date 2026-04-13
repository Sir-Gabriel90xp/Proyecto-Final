package vista;

import controlador.ControladorUsuarios;
import modelo.Usuario;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * VISTA: pantalla de gestion de usuarios con tabla y botones CRUD.
 * MVC - Vista.
 */
public class VentanaUsuarios extends JFrame {

    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private JButton btnNuevo, btnActualizar, btnEliminar, btnVolver;

    public VentanaUsuarios(JFrame ventanaAnterior) {
        initComponents();
        new ControladorUsuarios(this, ventanaAnterior);
    }

    private void initComponents() {
        setTitle("Gestión de Usuarios");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(780, 500);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(new Color(20, 45, 100));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Titulo
        JLabel lblTitulo = new JLabel("Clientes Registrados");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitulo.setForeground(Color.WHITE);
        panel.add(lblTitulo, BorderLayout.NORTH);

        // Tabla de usuarios
        String[] columnas = {"ID", "Nombre", "Apellido", "Teléfono", "Email", "Usuario"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tabla = new JTable(modeloTabla);
        estilizarTabla();

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(70, 130, 200)));
        panel.add(scroll, BorderLayout.CENTER);

        // Botones inferiores
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        panelBotones.setOpaque(false);

        btnNuevo     = crearBoton("+ Nuevo",    new Color(40, 167, 69));
        btnActualizar = crearBoton("✏ Actualizar", new Color(0, 123, 255));
        btnEliminar  = crearBoton("🗑 Eliminar",  new Color(220, 53, 69));
        btnVolver    = crearBoton("← Volver",    new Color(108, 117, 125));

        panelBotones.add(btnNuevo);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnVolver);
        panel.add(panelBotones, BorderLayout.SOUTH);

        add(panel);
        setVisible(true);
    }

    private void estilizarTabla() {
        tabla.setRowHeight(28);
        tabla.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabla.setSelectionBackground(new Color(70, 130, 200));
        tabla.setSelectionForeground(Color.WHITE);
        tabla.setGridColor(new Color(180, 200, 230));
        tabla.getTableHeader().setBackground(new Color(30, 60, 120));
        tabla.getTableHeader().setForeground(Color.WHITE);
        tabla.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tabla.getColumnModel().getColumn(0).setMaxWidth(50); // columna ID estrecha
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

    /**
     * Carga la lista de usuarios en la tabla.
     */
    public void cargarUsuarios(java.util.List<Usuario> lista) {
        modeloTabla.setRowCount(0);
        for (Usuario u : lista) {
            modeloTabla.addRow(new Object[]{
                u.getId(), u.getNombre(), u.getApellido(),
                u.getTelefono(), u.getEmail(), u.getUserName()
            });
        }
    }

    /**
     * Devuelve el ID del usuario seleccionado en la tabla, o -1 si no hay seleccion.
     */
    public int getIdSeleccionado() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) return -1;
        return (int) modeloTabla.getValueAt(fila, 0);
    }

    // ENCAPSULAMIENTO: getters
    public JTable getTabla()          { return tabla; }
    public JButton getBtnNuevo()      { return btnNuevo; }
    public JButton getBtnActualizar() { return btnActualizar; }
    public JButton getBtnEliminar()   { return btnEliminar; }
    public JButton getBtnVolver()     { return btnVolver; }
}
