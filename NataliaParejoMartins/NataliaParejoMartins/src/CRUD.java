import java.util.ArrayList;
import java.util.List;

public class CRUD {

	private List<Usuarios> listaUsuarios = new ArrayList<>();
	private List<Productos> listaProductos = new ArrayList<>();
	
	public CRUD(List<Usuarios> listaUsuarios, List<Productos> listaProductos) {
		this.listaUsuarios = listaUsuarios;
		this.listaProductos = listaProductos;
	}
	
	
	public CRUD() {

	}


	public boolean existeUsuario(int id_usuario) {
		for(Usuarios u : listaUsuarios) {
			if(u.getId_usuario() == id_usuario) {
				return true;
			}
		}
		return false;
	}
	
	public void listarUsuarios() {
	      for (Usuarios u : listaUsuarios) {
	          System.out.println(u);
	       }
	}

	
	public void crearUsuario(Usuarios usuario) {
		if(!existeUsuario(usuario.getId_usuario())) {
			listaUsuarios.add(usuario);
		}else {
			System.out.println("El usuario ya existe.");
		}
	}
	
	public void eliminarUsuario(int id) {
		if(existeUsuario(id)) {
			listaUsuarios.remove(id);
		}
	}
	
	public boolean actualizarUsuario(Usuarios usuarioActualizado) {
	    for (int i = 0; i < listaUsuarios.size(); i++) {
	        if (listaUsuarios.get(i).getId_usuario() == usuarioActualizado.getId_usuario()) {
	            listaUsuarios.set(i, usuarioActualizado);
	            return true;
	        }
	    }
	    return false;
	}

	
	public void listarProductos() {
	      for (Productos p : listaProductos) {
	          System.out.println(p);
	       }
	}
	
	public boolean existeProducto(int id_producto) {
		for(Productos p : listaProductos) {
			if(p.getId_producto() == id_producto) {
				return true;
			}
		}
		return false;
	}
	
	public void crearProducto(Productos producto) {
		if(!existeProducto(producto.getId_producto())) {
			listaProductos.add(producto);
		}
	}
	
	public void eliminarProducto(Productos producto) {
		if(existeProducto(producto.getId_producto())) {
			listaProductos.remove(producto);
		}
	}
	
	public boolean actualizarProductos(Productos productoActualizado) {
	    for (int i = 0; i < listaProductos.size(); i++) {
	        if (listaProductos.get(i).getId_producto() == productoActualizado.getId_producto()) {
	        	listaProductos.set(i, productoActualizado);
	            return true;
	        }
	    }
	    return false;
	}
	
	

}
