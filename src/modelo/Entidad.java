package modelo;

/**
 * ABSTRACCION: clase abstracta que representa una entidad generica del sistema.
 * No se puede instanciar directamente; sirve como base para Usuario y Producto.
 *
 * HERENCIA: Usuario y Producto heredan de esta clase, reutilizando el atributo 'id'
 * y el metodo abstracto 'getDescripcion()'.
 */
public abstract class Entidad {

    // ENCAPSULAMIENTO: atributo privado, accedido solo por getters/setters
    private int id;

    public Entidad() {}

    public Entidad(int id) {
        this.id = id;
    }

    // ENCAPSULAMIENTO: getter y setter controlados
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    /**
     * ABSTRACCION + POLIMORFISMO: cada subclase implementa este metodo
     * a su manera, describiendo sus propios datos.
     */
    public abstract String getDescripcion();
}
