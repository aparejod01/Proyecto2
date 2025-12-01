public class Productos {
    private int id_producto;
    private String nombre_producto, descripcion;
    private double precio;
    private Usuarios usuario;
    private Categoria categoria;

    public enum Categoria {
        ALIMENTACION,
        ROPA,
        HIGIENE,
        ELECTRONICA
    }

    public Productos(int id_producto, String nombre_producto, String descripcion, double precio, Usuarios usuario,
            Categoria categoria) {
        this.id_producto = id_producto;
        this.nombre_producto = nombre_producto;
        this.descripcion = descripcion;
        this.precio = precio;
        this.usuario = usuario;
        this.categoria = categoria;
    }

    public int getId_producto() {
        return id_producto;
    }

    public void setId_producto(int id_producto) {
        this.id_producto = id_producto;
    }

    public String getNombre_producto() {
        return nombre_producto;
    }

    public void setNombre_producto(String nombre_producto) {
        this.nombre_producto = nombre_producto;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public Usuarios getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuarios usuario) {
        this.usuario = usuario;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    @Override
    public String toString() {
        return "Productos [id_producto=" + id_producto + ", nombre_producto=" + nombre_producto + 
               ", descripcion=" + descripcion + ", precio=" + precio + 
               ", id_usuario=" + usuario.getId_usuario() + ", categoria=" + categoria + "]";
    }

}
