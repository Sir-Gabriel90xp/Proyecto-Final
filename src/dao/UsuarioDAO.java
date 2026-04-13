package dao;

import modelo.Usuario;
import util.Conexion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * PATRON DAO: implementacion concreta para la tabla 'usuarios'.
 * POLIMORFISMO: implementa la interfaz IDAO con logica especifica para Usuario.
 */
public class UsuarioDAO implements IDAO<Usuario> {

    private Connection conn;

    private String colId       = "idUser";
    private String colUserName = "UserName";
    private String colNombre   = "Nombre";
    private String colApellido = "Apellido";
    private String colTelefono = "Telefono";
    private String colEmail    = "Email";
    private String colPassword = "Password";

    public UsuarioDAO() {
        this.conn = Conexion.getInstancia().getConnection();
        detectarColumnas();
    }

    private void detectarColumnas() {
        try {
            DatabaseMetaData meta = conn.getMetaData();
            ResultSet cols = meta.getColumns(null, null, "usuarios", null);
            while (cols.next()) {
                String col = cols.getString("COLUMN_NAME");
                String low = col.toLowerCase();
                if (low.equals("iduser") || low.equals("id_user") || low.equals("id"))
                    colId = col;
                else if (low.equals("username") || low.equals("user_name") || low.equals("usuario"))
                    colUserName = col;
                else if (low.equals("nombre"))
                    colNombre = col;
                else if (low.equals("apellido"))
                    colApellido = col;
                else if (low.equals("telefono") || low.equals("teléfono"))
                    colTelefono = col;
                else if (low.equals("email") || low.equals("correo"))
                    colEmail = col;
                else if (low.equals("password") || low.equals("contraseña"))
                    colPassword = col;
            }
            System.out.println("Columnas usuarios detectadas: " + colId + ", " + colUserName + ", " + colNombre);
        } catch (SQLException e) {
            System.err.println("No se pudieron detectar columnas usuarios: " + e.getMessage());
        }
    }

    @Override
    public boolean insertar(Usuario u) {
        String sql = "INSERT INTO usuarios (" + colUserName + ", " + colNombre + ", " + colApellido + ", " + colTelefono + ", " + colEmail + ", " + colPassword + ") VALUES (?,?,?,?,?,?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, u.getUserName());
            ps.setString(2, u.getNombre());
            ps.setString(3, u.getApellido());
            ps.setString(4, u.getTelefono());
            ps.setString(5, u.getEmail());
            ps.setString(6, u.getPassword());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al insertar usuario: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean actualizar(Usuario u) {
        String sql = "UPDATE usuarios SET " + colUserName + "=?, " + colNombre + "=?, " + colApellido + "=?, " + colTelefono + "=?, " + colEmail + "=?, " + colPassword + "=? WHERE " + colId + "=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, u.getUserName());
            ps.setString(2, u.getNombre());
            ps.setString(3, u.getApellido());
            ps.setString(4, u.getTelefono());
            ps.setString(5, u.getEmail());
            ps.setString(6, u.getPassword());
            ps.setInt(7, u.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar usuario: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM usuarios WHERE " + colId + "=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar usuario: " + e.getMessage());
            return false;
        }
    }

    @Override
    public Usuario buscarPorId(int id) {
        String sql = "SELECT * FROM usuarios WHERE " + colId + "=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapear(rs);
        } catch (SQLException e) {
            System.err.println("Error al buscar usuario: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<Usuario> obtenerTodos() {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuarios";
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) lista.add(mapear(rs));
        } catch (SQLException e) {
            System.err.println("Error al obtener usuarios: " + e.getMessage());
        }
        return lista;
    }

    public Usuario login(String userName, String password) {
        String sql = "SELECT * FROM usuarios WHERE " + colUserName + "=? AND " + colPassword + "=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, userName);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapear(rs);
        } catch (SQLException e) {
            System.err.println("Error en login: " + e.getMessage());
        }
        return null;
    }

    public boolean existeUserName(String userName) {
        String sql = "SELECT COUNT(*) FROM usuarios WHERE " + colUserName + "=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, userName);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1) > 0;
        } catch (SQLException e) {
            System.err.println("Error al verificar usuario: " + e.getMessage());
        }
        return false;
    }

    private Usuario mapear(ResultSet rs) throws SQLException {
        return new Usuario(
            rs.getInt(colId),
            rs.getString(colUserName),
            rs.getString(colNombre),
            rs.getString(colApellido),
            rs.getString(colTelefono),
            rs.getString(colEmail),
            rs.getString(colPassword)
        );
    }
}
