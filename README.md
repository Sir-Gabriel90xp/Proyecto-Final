# Sistema de Gestión de Productos de Almacén

## Descripción
Sistema de escritorio desarrollado en Java con Swing para gestionar usuarios y productos de almacén.

## Tecnologías
- Java 11+
- Swing / AWT
- MySQL (conexión remota provista)
- Conector: `mysql-connector-j-8.x.jar`

---

## Patrones de Diseño Aplicados

| Patrón    | Ubicación                          | Descripción                                      |
|-----------|------------------------------------|--------------------------------------------------|
| Singleton | `util/Conexion.java`               | Una sola instancia de conexión a la BD           |
| DAO       | `dao/IDAO.java`, `UsuarioDAO`, `ProductoDAO` | Separa acceso a datos de la lógica     |
| MVC       | Paquetes `modelo`, `vista`, `controlador` | Separa interfaz, lógica y datos          |

---

## Pilares OOP Aplicados

| Pilar           | Dónde                                          |
|-----------------|------------------------------------------------|
| Abstracción     | `Entidad.java` (clase abstracta), `IDAO.java` (interfaz) |
| Encapsulamiento | Todos los modelos y vistas (atributos `private` + getters/setters) |
| Herencia        | `Usuario extends Entidad`, `Producto extends Entidad` |
| Polimorfismo    | `getDescripcion()` distinto en cada modelo; `IDAO<T>` implementado por `UsuarioDAO` y `ProductoDAO` |

---

## Estructura del Proyecto

```
AlmacenApp/
└── src/
    ├── Main.java
    ├── modelo/
    │   ├── Entidad.java       ← Clase abstracta base (Abstracción + Herencia)
    │   ├── Usuario.java       ← Hereda de Entidad
    │   └── Producto.java      ← Hereda de Entidad
    ├── dao/
    │   ├── IDAO.java          ← Interfaz genérica DAO (Abstracción)
    │   ├── UsuarioDAO.java    ← CRUD tabla usuarios
    │   └── ProductoDAO.java   ← CRUD tabla productos
    ├── vista/
    │   ├── VentanaLogin.java
    │   ├── VentanaRegistro.java
    │   ├── VentanaPrincipal.java
    │   ├── VentanaUsuarios.java
    │   ├── VentanaFormUsuario.java
    │   ├── VentanaProductos.java
    │   └── VentanaFormProducto.java
    ├── controlador/
    │   ├── ControladorLogin.java
    │   ├── ControladorRegistro.java
    │   ├── ControladorPrincipal.java
    │   ├── ControladorUsuarios.java
    │   └── ControladorProductos.java
    └── util/
        └── Conexion.java      ← Singleton de conexión a BD
```

---

## Configuración en IntelliJ IDEA

1. **Abrir el proyecto**: `File → Open` → selecciona la carpeta `AlmacenApp`
2. **Marcar src como Sources Root**: clic derecho en `src` → `Mark Directory as → Sources Root`
3. **Agregar el driver MySQL**:
   - Descarga `mysql-connector-j-8.x.x.jar` desde [MySQL Downloads](https://dev.mysql.com/downloads/connector/j/)
   - Ve a `File → Project Structure → Modules → Dependencies → + → JARs`
   - Selecciona el `.jar` descargado
4. **Configurar el JDK**: `File → Project Structure → SDK` → selecciona Java 11+
5. **Ejecutar**: clic derecho en `Main.java` → `Run 'Main.main()'`

## Configuración en NetBeans

1. `File → New Project → Java Application` → desmarca "Create Main Class"
2. Clic derecho en `Source Packages` → `New → Java Package` → crea: `modelo`, `dao`, `vista`, `controlador`, `util`
3. Copia cada archivo `.java` en su paquete correspondiente
4. Clic derecho en el proyecto → `Properties → Libraries → Add JAR/Folder` → agrega el conector MySQL
5. Clic derecho en `Main.java` → `Run File`

---

## Conexión a la Base de Datos
La conexión ya está configurada en `util/Conexion.java` con los datos remotos del proyecto.

**Tablas utilizadas:**
- `usuarios` (idUser, UserName, Nombre, Apellido, Telefono, Email, Password)
- `productos` (idProducto, NombreProducto, MarcaProducto, CategoriaProducto, PrecioProducto, StockProducto)
