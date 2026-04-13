package modelo;

/**
 * HERENCIA: Usuario hereda de Entidad, obteniendo el campo 'id' y la
 * obligacion de implementar getDescripcion().
 *
 * ENCAPSULAMIENTO: todos los atributos son privados y se acceden mediante
 * getters y setters publicos.
 */
public class Usuario extends Entidad {

    private String userName;
    private String nombre;
    private String apellido;
    private String telefono;
    private String email;
    private String password;

    public Usuario() {}

    public Usuario(int id, String userName, String nombre, String apellido,
                   String telefono, String email, String password) {
        super(id);
        this.userName  = userName;
        this.nombre    = nombre;
        this.apellido  = apellido;
        this.telefono  = telefono;
        this.email     = email;
        this.password  = password;
    }

    // Constructor sin id (para registro nuevo)
    public Usuario(String userName, String nombre, String apellido,
                   String telefono, String email, String password) {
        this.userName  = userName;
        this.nombre    = nombre;
        this.apellido  = apellido;
        this.telefono  = telefono;
        this.email     = email;
        this.password  = password;
    }

    // ENCAPSULAMIENTO: getters y setters
    public String getUserName()  { return userName; }
    public void setUserName(String userName) { this.userName = userName; }

    public String getNombre()    { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido()  { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getTelefono()  { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getEmail()     { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword()  { return password; }
    public void setPassword(String password) { this.password = password; }

    /**
     * POLIMORFISMO: implementacion de getDescripcion() especifica para Usuario.
     * La clase Producto tendra su propia version de este metodo.
     */
    @Override
    public String getDescripcion() {
        return nombre + " " + apellido + " | @" + userName + " | " + email;
    }

    @Override
    public String toString() {
        return nombre + " " + apellido;
    }
}
