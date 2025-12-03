public class Productos {
    private int id_producto;
    private String nombre_producto, descripcion;
    private double precio;
    private int usuario;
    private String categoria;      

    public Productos(int id_producto, String nombre_producto, String descripcion, double precio, Usuarios usuario,
            String categoria) {
        this.id_producto = id_producto;
        this.nombre_producto = nombre_producto;
        this.descripcion = descripcion;
        this.precio = precio;
        this.usuario = usuario.getId_usuario();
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

    public int getUsuario() {
        return usuario;
    }

    public void setUsuario(int usuario) {
        this.usuario = usuario;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
		this.categoria = categoria;
	}

	@Override
    public String toString() {
        return "Productos [id_producto=" + id_producto + ", nombre_producto=" + nombre_producto + 
               ", descripcion=" + descripcion + ", precio=" + precio + 
               ", id_usuario=" + usuario + ", categoria=" + categoria + "]";
    }

}
