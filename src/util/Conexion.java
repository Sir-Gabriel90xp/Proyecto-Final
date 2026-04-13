package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * PATRON DE DISEÑO: SINGLETON
 * Garantiza que solo exista UNA instancia de la conexion a la base de datos
 * en toda la aplicacion. Evita multiples conexiones innecesarias.
 */
public class Conexion {

    // SINGLETON: instancia unica de la clase
    private static Conexion instancia;
    private Connection connection;

    // Datos de conexion remota provistos por el proyecto
    private static final String URL      = "jdbc:mysql://almacenitla-db-itla-3837.e.aivencloud.com:25037/almacenitlafinal?useSSL=true&serverTimezone=UTC";
    private static final String USUARIO  = "avnadmin";
    private static final String PASSWORD = "AVNS_pPa2xcIg1UbjOzcsoMg";

    // ENCAPSULAMIENTO: constructor privado para que nadie pueda instanciar desde afuera
    private Conexion() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(URL, USUARIO, PASSWORD);
            System.out.println("Conexion exitosa a la base de datos.");
        } catch (ClassNotFoundException | SQLException e) {
            System.err.println("Error al conectar: " + e.getMessage());
        }
    }

    /**
     * SINGLETON: metodo estatico que devuelve la unica instancia.
     * Si no existe, la crea. Si ya existe, la reutiliza.
     */
    public static Conexion getInstancia() {
        if (instancia == null || !instancia.isValida()) {
            instancia = new Conexion();
        }
        return instancia;
    }

    // ENCAPSULAMIENTO: acceso controlado a la conexion
    public Connection getConnection() {
        return connection;
    }

    private boolean isValida() {
        try {
            return connection != null && !connection.isClosed();
        } catch (SQLException e) {
            return false;
        }
    }
}
