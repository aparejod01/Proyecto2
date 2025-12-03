import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class CRUD {
	
	/**
	 * Listas que contendrán la información de los objetos
	 */

	private static List<Usuarios> listaUsuarios = new ArrayList<>();
	private static List<Productos> listaProductos = new ArrayList<>();
	
	/**
	 * Constructor sin parámetros
	 */
	public CRUD() {

	}
	
	
	/**
	 * Constructor con parámetros
	 * @param listaUsuarios
	 * @param listaProductos
	 */
	public CRUD(List<Usuarios> listaUsuarios, List<Productos> listaProductos) {
		CRUD.listaUsuarios = listaUsuarios;
		CRUD.listaProductos = listaProductos;
	}

	
	/**
	 * Método que determina si el usuario existe mediante su ID, que usaremos como control de errores en otros métodos
	 * @param id_usuario
	 * @return true si el usuario existe
	 * @return false si el usuario no existe
	 */
	public boolean existeUsuario(int id_usuario) {
		for(Usuarios u : listaUsuarios) {
			if(u.getId_usuario() == id_usuario) {
				return true;
			}
		}
		return false;
	}
	
	
	/**
	 * Método que recorre la lista de los usuarios y la imprime
	 */
	public void listarUsuarios() {
	      for (Usuarios u : listaUsuarios) {
	          System.out.println(u);
	       }
	}

	
	/**
	 * Método que crea usuarios, teniendo en cuenta el método existeUsuario(), para asegurarse y que no haya duplicados.
	 * @param usuario
	 */
	public void crearUsuario(Usuarios usuario) {
		if(!existeUsuario(usuario.getId_usuario())) {
			listaUsuarios.add(usuario);
			System.out.println("Usuario añadido correctamente");
		}else {
			System.out.println("El usuario ya existe.");
		}
	}
	
	/**
	 * Método que elimina usuarios, teniendo en cuenta el método existeUsuario(), para eliminar un registro que exista.
	 * @param id
	 */
	public void eliminarUsuario(int id) {
	    Usuarios usuarioAEliminar = null;
	    for (Usuarios u : listaUsuarios) {
	        if (u.getId_usuario() == id) {
	            usuarioAEliminar = u;
	            break;
	        }
	    }
	    if (usuarioAEliminar != null) {
	        listaUsuarios.remove(usuarioAEliminar);
	        System.out.println("Usuario eliminado correctamente.");
	    } else {
	        System.out.println("No se encontró un usuario con ID: " + id);
	    }
	}

	
	/**
	 * Método que actualiza los usuarios, usando el ID que introduzca el usuario,
	 * para que al añadir los registros de nuevo se mantenga la integridad referencial.
	 * @param id
	 * @param usuarioActualizado
	 * @return true si el usuario se ha actualizado
	 * @return false si no se ha podido actualizar.
	 */
	public boolean actualizarUsuario(int id, Usuarios usuarioActualizado) {
	    for (int i = 0; i < listaUsuarios.size(); i++) {
	        if (listaUsuarios.get(i).getId_usuario() == id) {
	            usuarioActualizado.setId_usuario(id);
	            listaUsuarios.set(i, usuarioActualizado);
	            System.out.println("Usuario actualizado correctamente.");
	            return true;
	        }
	    }
	    System.out.println("No se encontró un usuario con el ID: " + id);
	    return false;
	}

	/**
	 * Método que determina si el producto existe mediante su ID, que usaremos como control de errores en otros métodos
	 * @param id_producto
	 * @return true si el producto existe
	 * @return false si el producto no existe
	 */
	public boolean existeProducto(int id_producto) {
		for(Productos p : listaProductos) {
			if(p.getId_producto() == id_producto) {
				return true;
			}
		}
		return false;
	}
	
	
	/**
	 * Método que recorre la lista de los productos y la imprime
	 */
	public void listarProductos() {
	      for (Productos p : listaProductos) {
	          System.out.println(p);
	       }
	}
	
	
	/**
	 * Método que crea productos, teniendo en cuenta el método existeProducto(), para asegurarse y que no haya duplicados.
	 * @param producto
	 */
	public void crearProducto(Productos producto) {
		if(!existeProducto(producto.getId_producto())) {
			listaProductos.add(producto);
		}
	}
	
	
	/**
	 * Método que elimina productos, teniendo en cuenta el método existeProducto(), para eliminar un registro que exista
	 * @param id
	 */
	public void eliminarProducto(int id) {
	    Productos productoAEliminar = null;
	    for (Productos p: listaProductos) {
	        if (p.getId_producto() == id) {
	            productoAEliminar = p;
	            break;
	        }
	    }
	    if (productoAEliminar != null) {
	        listaProductos.remove(productoAEliminar);
	        System.out.println("Producto eliminado correctamente.");
	    } else {
	        System.out.println("No se encontró un producto con ID: " + id);
	    }
	}
	

	/**
	 * Método que actualiza los productos, usando el ID que introduzca el producto,
	 * para que al añadir los registros de nuevo se mantenga la integridad referencial.
	 * @param id
	 * @param actualizarProductos
	 * @return true si el producto se ha actualizado.
	 * @return false si no se ha podido actualizar. 
	 */
	public boolean actualizarProductos(int id, Productos actualizarProductos) {
	    for (int i = 0; i < listaUsuarios.size(); i++) {
	        if (listaProductos.get(i).getId_producto() == id) {
	        	actualizarProductos.setId_producto(id);
	        	listaProductos.set(i, actualizarProductos);
	            System.out.println("Producto actualizado correctamente.");
	            return true;
	        }
	    }
	    System.out.println("No se encontró un producto con el ID: " + id);
	    return false;
	}
	
	
	/**
	 * Método que te devuelve un usuario, recorriendo la lista y buscando por ID
	 * @param id
	 * @return usuario, si existe
	 * @return null si el usuario no existe
	 */
	public static Usuarios obtenerUsuarioPorId(int id) {
	    for (Usuarios u : listaUsuarios) {
	        if (u.getId_usuario() == id) {
	            return u;
	        }
	    }
	    return null;
	}

	/**
	 * Método que se usa para la persistencia de datos mediante la conexión a una base de datos para bajarnos los datos
	 */
	public static void importarUsuarios() {
        try {
            Class.forName("com.mysql.jdbc.Driver");
            java.sql.Connection conexion = DriverManager.getConnection("jdbc:mysql://localhost/allmyproducts", "root", "");
            Statement sentencia = conexion.createStatement();
            
            String sql = "SELECT * FROM USUARIOS";
            ResultSet resul = sentencia.executeQuery(sql);

            listaUsuarios.clear();

            while (resul.next()) {
                Usuarios u = new Usuarios(
                    resul.getInt(1),         
                    resul.getString(2),       
                    resul.getString(3),       
                    resul.getString(4),       
                    resul.getDouble(5)        
                );
                listaUsuarios.add(u);
            }
            System.out.printf("Se han importado %d usuarios.%n", listaUsuarios.size());

            resul.close();
            sentencia.close();
            conexion.close();

        } catch (ClassNotFoundException cn) {
            cn.printStackTrace();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
	
	
	/**
	 * Método que se usa para la persistencia de datos mediante la conexión a una base de datos para subir los datos
	 */
    public static void exportarUsuarios() {
        try {
            Class.forName("com.mysql.jdbc.Driver");
			Connection conexion = DriverManager.getConnection("jdbc:mysql://localhost/allmyproducts", "root", "");
            Statement sentencia = conexion.createStatement();

            sentencia.executeUpdate("DELETE FROM PRODUCTOS");
            sentencia.executeUpdate("DELETE FROM USUARIOS");

            for (Usuarios u : listaUsuarios) {
                String sql = "INSERT INTO USUARIOS VALUES (" 
                           + u.getId_usuario() + ", '" 
                           + u.getNombre_completo() + "', '" 
                           + u.getEmail() + "', '" 
                           + u.getContrasena() + "', " 
                           + u.getReputacion() + ")";
                
                sentencia.executeUpdate(sql);
            }
            System.out.println("Datos exportados correctamente a MySQL.");

            sentencia.close();
            conexion.close();

        } catch (ClassNotFoundException cn) {
            cn.printStackTrace();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    
    /**
	 * Método que se usa para la persistencia de datos mediante la conexión a una base de datos para bajarnos los datos
	 */
    public static void importarProductos() {
        try {
            Class.forName("com.mysql.jdbc.Driver");
            java.sql.Connection conexion = DriverManager.getConnection("jdbc:mysql://localhost/allMyProducts", "root", "");
            Statement sentencia = conexion.createStatement();
            
            String sql = "SELECT * FROM PRODUCTOS";
            ResultSet resul = sentencia.executeQuery(sql);

            listaProductos.clear();

            while (resul.next()) {
            	int idUsuario = resul.getInt(5);
            	Usuarios u = CRUD.obtenerUsuarioPorId(idUsuario);
                Productos p = new Productos(
                    resul.getInt(1),         
                    resul.getString(2),       
                    resul.getString(3), 
                    resul.getDouble(4),
                    u,  
                    resul.getString(6)        
                );
                listaProductos.add(p);
            }
            System.out.printf("Se han importado %d productos.%n", listaProductos.size());

            resul.close();
            sentencia.close();
            conexion.close();

        } catch (ClassNotFoundException cn) {
            cn.printStackTrace();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
	 * Método que se usa para la persistencia de datos mediante la conexión a una base de datos para subir los datos
	 */
    public static void exportarProductos() {
        try {
            Class.forName("com.mysql.jdbc.Driver");
			Connection conexion = DriverManager.getConnection("jdbc:mysql://localhost/allmyproducts", "root", "");
            Statement sentencia = conexion.createStatement();

            sentencia.executeUpdate("DELETE FROM PRODUCTOS");

            for (Productos p : listaProductos) {
                String sql = "INSERT INTO PRODUCTOS VALUES (" 
                           + p.getId_producto() + ", '" 
                           + p.getNombre_producto() + "', '" 
                           + p.getDescripcion() + "', '" 
                           + p.getPrecio() + "', " 
                           + p.getUsuario() + ", '" 
                           + p.getCategoria() + ")";
                
                sentencia.executeUpdate(sql);
            }
            System.out.println("Datos exportados correctamente a MySQL.");

            sentencia.close();
            conexion.close();

        } catch (ClassNotFoundException cn) {
            cn.printStackTrace();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    
    public static void ejecutarScriptMySQL() {
		//Creamos una variable con la ruta del fichero
		File scriptFile = new File("./script_bd_products.sql");
		System.out.println("\n\nFichero de consulta : " + scriptFile.getName());
		System.out.println("Convirtiendo el fichero a cadena...");
		
		//Hacemos el bufferedReader para ir leyendo cadena a cadena
		BufferedReader entrada = null;
		
		try {
			//inicializamos el buffered con el fichero y el fileReader que le va leyendo y guardandolo en el bufferedReader
				entrada = new BufferedReader(new FileReader(scriptFile));
			}catch (FileNotFoundException e) {
				System.out.println("ERROR NO HAY FILE: " + e.getMessage());
			}
		
		String linea = null;
		StringBuilder stringBuilder = new StringBuilder();
		String salto = System.getProperty("line.separator");
		
		try {
			//con el while va leyendo el bufferedReader almacenado en "entrada" y lo va almacenando en la variable linea
			while((linea = entrada.readLine()) != null){
			//va añadiendo la linea y el salto de linea
				stringBuilder.append(linea);
				stringBuilder.append(salto);
			}
			
			}catch(IOException e) {
				System.out.println("ERROR DE E/S, al operar  " + e.getMessage());
			}
		
		//Almacenamos lo que habia en el stringBuilder que habia leido el bufferedReader con el contenido del fichero
		String consulta = stringBuilder.toString();
		System.out.println(consulta);
		
		//Con la consulta ya almacenada en la variable consulta de lo que hemos leido con el Bufferedreader, con el FileReader
		//y el StringBuilder ya realizamos la conexion
		try {
			Class.forName("com.mysql.jdbc.Driver");
		}catch(ClassNotFoundException cn) {
			System.out.println("ERROR EN EL DRIVER: " + cn.getMessage());
		}
		//añadimos esa propiedad en la conexion para que no nos de error
		try {
			Connection conexion = DriverManager.getConnection("jdbc:mysql://localhost/allmyproducts?allowMultiQueries=true", "root", "");
			Statement sents = conexion.createStatement();
			int res = sents.executeUpdate(consulta);
			System.out.println("Script creado con éxito, res = " + res);
			conexion.close();
			sents.close();
		}catch(SQLException e) {
			System.out.println("ERROR AL EJECUTAR EL SCRIPT: " + e.getMessage());
		}			
	}
}
