package dao;

import java.util.List;

/**
 * PATRON DE DISEÑO: DAO (Data Access Object)
 * Esta interfaz define el contrato generico para el acceso a datos.
 * Separa la logica de negocio del acceso a la base de datos.
 *
 * ABSTRACCION: define QUE operaciones existen sin especificar COMO se hacen.
 * POLIMORFISMO: UsuarioDAO y ProductoDAO implementan estos metodos cada uno
 * a su manera, segun su tabla correspondiente.
 *
 * @param <T> Tipo de entidad (Usuario, Producto, etc.)
 */
public interface IDAO<T> {
    boolean insertar(T entidad);
    boolean actualizar(T entidad);
    boolean eliminar(int id);
    T       buscarPorId(int id);
    List<T> obtenerTodos();
}
