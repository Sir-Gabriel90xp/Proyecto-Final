package dao;

import modelo.Producto;
import util.Conexion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * PATRON DAO: implementacion concreta para la tabla 'productos'.
 * POLIMORFISMO: implementa IDAO con logica especifica para Producto.
 */
public class ProductoDAO implements IDAO<Producto> {

    private Connection conn;

    // Nombres de columnas — se detectan automaticamente al iniciar
    private String colId       = "idProducto";
    private String colNombre   = "NombreProducto";
    private String colMarca    = "MarcaProducto";
    private String colCat      = "CategoriaProducto";
    private String colPrecio   = "PrecioProducto";
    private String colStock    = "StockProducto";

    public ProductoDAO() {
        this.conn = Conexion.getInstancia().getConnection();
        detectarColumnas();
    }

    /**
     * Detecta los nombres exactos de las columnas de la BD en tiempo de ejecucion.
     * Resuelve diferencias entre mayusculas/minusculas entre entornos.
     */
    private void detectarColumnas() {
        try {
            DatabaseMetaData meta = conn.getMetaData();
            ResultSet cols = meta.getColumns(null, null, "productos", null);
            while (cols.next()) {
                String col = cols.getString("COLUMN_NAME");
                String low = col.toLowerCase();
                if (low.equals("idproducto") || low.equals("id_producto") || low.equals("id"))
                    colId = col;
                else if (low.equals("nombreproducto") || low.equals("nombre"))
                    colNombre = col;
                else if (low.equals("marcaproducto") || low.equals("marca"))
                    colMarca = col;
                else if (low.equals("categoriaproducto") || low.equals("categoria"))
                    colCat = col;
                else if (low.equals("precioproducto") || low.equals("precio"))
                    colPrecio = col;
                else if (low.equals("stockproducto") || low.equals("stock") || low.equals("cantidaddisponible") || low.equals("cantidad") || low.equals("cantidad_disponible"))
                    colStock = col;
            }
            System.out.println("Columnas productos detectadas: " + colId + ", " + colNombre + ", " + colMarca + ", " + colCat + ", " + colPrecio + ", " + colStock);
        } catch (SQLException e) {
            System.err.println("No se pudieron detectar columnas, usando nombres por defecto: " + e.getMessage());
        }
    }

    @Override
    public boolean insertar(Producto p) {
        String sql = "INSERT INTO productos (" + colNombre + ", " + colMarca + ", " + colCat + ", " + colPrecio + ", " + colStock + ") VALUES (?,?,?,?,?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getMarca());
            ps.setString(3, p.getCategoria());
            ps.setDouble(4, p.getPrecio());
            ps.setInt(5, p.getStock());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al insertar producto: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean actualizar(Producto p) {
        String sql = "UPDATE productos SET " + colNombre + "=?, " + colMarca + "=?, " + colCat + "=?, " + colPrecio + "=?, " + colStock + "=? WHERE " + colId + "=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getMarca());
            ps.setString(3, p.getCategoria());
            ps.setDouble(4, p.getPrecio());
            ps.setInt(5, p.getStock());
            ps.setInt(6, p.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar producto: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM productos WHERE " + colId + "=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar producto: " + e.getMessage());
            return false;
        }
    }

    @Override
    public Producto buscarPorId(int id) {
        String sql = "SELECT * FROM productos WHERE " + colId + "=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapear(rs);
        } catch (SQLException e) {
            System.err.println("Error al buscar producto: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<Producto> obtenerTodos() {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT * FROM productos";
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) lista.add(mapear(rs));
        } catch (SQLException e) {
            System.err.println("Error al obtener productos: " + e.getMessage());
        }
        return lista;
    }

    private Producto mapear(ResultSet rs) throws SQLException {
        return new Producto(
            rs.getInt(colId),
            rs.getString(colNombre),
            rs.getString(colMarca),
            rs.getString(colCat),
            rs.getDouble(colPrecio),
            rs.getInt(colStock)
        );
    }
}
