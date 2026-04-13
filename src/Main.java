import vista.VentanaLogin;

import javax.swing.*;

/**
 * PUNTO DE ENTRADA del Sistema de Gestión de Almacén.
 *
 * Patrones de diseño utilizados y comentados en el código:
 *  - SINGLETON : util/Conexion.java         → una sola conexión a BD
 *  - DAO        : dao/IDAO.java, UsuarioDAO, ProductoDAO → acceso a datos
 *  - MVC        : paquetes vista/controlador/modelo     → separación de capas
 *
 * Pilares OOP aplicados y comentados:
 *  - ABSTRACCIÓN    : modelo/Entidad.java, dao/IDAO.java
 *  - ENCAPSULAMIENTO: todos los modelos y vistas (atributos privados + getters/setters)
 *  - HERENCIA       : Usuario y Producto extienden Entidad
 *  - POLIMORFISMO   : getDescripcion() en Usuario y Producto; IDAO implementado por ambos DAOs
 */
public class Main {
    public static void main(String[] args) {
        // Look and Feel nativo del sistema operativo
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        // Lanzar en el hilo de eventos de Swing (buena practica)
        SwingUtilities.invokeLater(VentanaLogin::new);
    }
}
