package modelo;

/**
 * HERENCIA: Producto hereda de Entidad.
 * ENCAPSULAMIENTO: atributos privados con acceso mediante getters/setters.
 */
public class Producto extends Entidad {

    private String nombre;
    private String marca;
    private String categoria;
    private double precio;
    private int    stock;

    public Producto() {}

    public Producto(int id, String nombre, String marca, String categoria,
                    double precio, int stock) {
        super(id);
        this.nombre    = nombre;
        this.marca     = marca;
        this.categoria = categoria;
        this.precio    = precio;
        this.stock     = stock;
    }

    // Constructor sin id (para producto nuevo)
    public Producto(String nombre, String marca, String categoria,
                    double precio, int stock) {
        this.nombre    = nombre;
        this.marca     = marca;
        this.categoria = categoria;
        this.precio    = precio;
        this.stock     = stock;
    }

    // ENCAPSULAMIENTO: getters y setters
    public String getNombre()     { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getMarca()      { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getCategoria()  { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public double getPrecio()     { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public int getStock()         { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    /**
     * POLIMORFISMO: implementacion de getDescripcion() especifica para Producto.
     * Distinta a la de Usuario, mismo metodo, comportamiento diferente.
     */
    @Override
    public String getDescripcion() {
        return nombre + " | " + marca + " | " + categoria +
               " | $" + precio + " | Stock: " + stock;
    }

    @Override
    public String toString() {
        return nombre;
    }
}
