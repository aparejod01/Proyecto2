import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;


public class Main {
	
	private static int opcion = 0;
	
	static CRUD crud = new CRUD();
	
	public static void main(String[] args) {
		CRUD.importarUsuarios();
		CRUD.importarProductos();
		menuPrincipal();						
	}
	
	public static void menuUsuarios() {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		try {
			do {
				System.out.println("\n---- MENÚ USUARIOS---- \n"
						+ "Selecciona una opción: \n"
						+ "1. Listar usuarios. \n"
						+ "2. Añadir usuarios. \n"
						+ "3. Eliminar usuarios. \n"
						+ "4. Actualizar usuarios. \n"
						+ "5. Salir.");
				opcion = Integer.parseInt(br.readLine());
				switch(opcion) {
					case 1: 
						System.out.println("Has seleccionado listar usuarios...");
						crud.listarUsuarios();
							break;
						case 2:
							System.out.println("Has seleccionado añadir usuarios...");
							int id = leerEntero("Introduce el ID: ");
							String nombre = leerCadena("Introduce un nombre: ");
							String email = leerCadena("Introduce un email: ");
							String contrasena = leerCadena("Introduce una contrasena: ");
							double reputacion = leerDouble("Introduce la reputación: ");
							crud.crearUsuario(new Usuarios(id, nombre, email, contrasena, reputacion));
							break;
						case 3:
							System.out.println("Has seleccionado eliminar usuario...");
							int idUser = leerEntero("Introduce el ID: ");
							crud.eliminarUsuario(idUser);
							break;
						case 4:
							System.out.println("Has seleccionado actualizar usuario...");
						
							int idUserAActualizar = leerEntero("Introduce el ID del usuario a actualizar");
							String nombreActualizado = leerCadena("Introduce un nombre: ");
							String emailActualizado = leerCadena("Introduce un email: ");
							String contrasenaActualizado = leerCadena("Introduce una contrasena: ");
							double reputacionActualizado = leerDouble("Introduce la reputación: ");
							Usuarios usuarioActualizado = new Usuarios(idUserAActualizar, nombreActualizado, emailActualizado, 
									contrasenaActualizado, reputacionActualizado);
							crud.actualizarUsuario(idUserAActualizar, usuarioActualizado);
							break;
						case 5:
							System.out.println("Has seleccionado salir...");
							menuPrincipal();
							break;
						default:
							System.out.println("Debes seleccionar una opción válida.");
							menuUsuarios();
							
				}
			}while(opcion!= 5);
		}catch(NumberFormatException | IOException nf) {
			nf.printStackTrace();
		}
		
	}
	
	public static void menuProductos() {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		try {
			do {
				System.out.println("\n---- MENÚ PRODUCTOS---- \n"
						+ "Selecciona una opción: \n"
						+ "1. Listar productos. \n"
						+ "2. Añadir productos. \n"
						+ "3. Eliminar productos. \n"
						+ "4. Actualizar productos. \n"
						+ "5. Salir.");
				opcion = Integer.parseInt(br.readLine());
				switch(opcion) {
				case 1: 
					System.out.println("Has seleccionado listar productos...");
					crud.listarProductos();
						break;
					case 2:
						System.out.println("Has seleccionado añadir productos...");
						int id = leerEntero("Introduce el ID: ");
						String nombre = leerCadena("Introduce un nombre: ");
						String descripcion = leerCadena("Introduce una descripcion: ");
						double precio = leerDouble("Introduce un precio: ");
						int idUsuario = leerEntero("Introduce el ID del usuario: ");
						Usuarios usuarioValido = CRUD.obtenerUsuarioPorId(idUsuario);
						
						String categoria = leerCadena("Introduce la categoría: [ALIMENTACION, ROPA, HIGIENE, ELECTRONICA]");
						switch(categoria.trim()) {
							case "alimentacion":
								categoria = Categoria.ALIMENTACION.toString();
								break;
							case "ropa":
								categoria = Categoria.ROPA.toString();
								break;
							case "higiene":
								categoria = Categoria.HIGIENE.toString();
								break;
							case "electronica":
								categoria = Categoria.ELECTRONICA.toString();
								break;
							default:
								System.out.println("Debes seleccionar una opción válida");
								break;
							
						}
						crud.crearProducto(new Productos(id, nombre, descripcion, precio, usuarioValido, categoria));
						break;
					case 3:
						System.out.println("Has seleccionado eliminar productos...");
						int idProducto = leerEntero("Introduce el ID: ");
						crud.eliminarProducto(idProducto);
						break;
					case 4:
						System.out.println("Has seleccionado actualizar productos...");
						
						int idProductoAActualizar = leerEntero("Introduce el ID del producto a actualizar");
						
						String nombreActualizado = leerCadena("Introduce un nombre: ");
						String descripcionActualizado = leerCadena("Introduce una descripcion: ");
						double precioActualizado = leerDouble("Introduce un precio: ");
						int idUsuarioActualizado = leerEntero("Introduce un ID de usuario: ");
						String categoriaActualizado = leerCadena("Introduce una categoría: [ALIMENTACION, ROPA, HIGIENE, ELECTRONICA]");
						
						switch(categoriaActualizado.trim()) {
						case "alimentacion":
							categoriaActualizado = Categoria.ALIMENTACION.toString();
							break;
						case "ropa":
							categoriaActualizado = Categoria.ROPA.toString();
							break;
						case "higiene":
							categoriaActualizado = Categoria.HIGIENE.toString();
							break;
						case "electronica":
							categoriaActualizado = Categoria.ELECTRONICA.toString();
							break;
						default:
							System.out.println("Debes seleccionar una opción válida");
							break;
						
					}
						
						Usuarios usuarioValidoAct = CRUD.obtenerUsuarioPorId(idUsuarioActualizado);

						Productos productosActualizado = new Productos(idProductoAActualizar, nombreActualizado, descripcionActualizado, 
								precioActualizado, usuarioValidoAct, categoriaActualizado);
						crud.actualizarProductos(idProductoAActualizar, productosActualizado);
						break;
					case 5:
						System.out.println("Has seleccionado salir...");
						menuPrincipal();
						break;
					default:
						System.out.println("Debes seleccionar una opción válida.");
						menuProductos();
				}
			}while(opcion!= 5);
		}catch(NumberFormatException | IOException nf) {
			nf.printStackTrace();
		}
		
	}
	
	public static void menuPrincipal() {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		try {
			do {
				System.out.println("\n ---- MENÚ PRINCIPAL ---- \n"
						+ "Selecciona una opción: \n"
						+ "1. Gestión usuarios. \n"
						+ "2. Gestión productos. \n"
						+ "3. Exportar datos. \n"
						+ "4. Importar datos. \n"
						+ "5. Importar copia de seguridad. \n"
						+ "6. Salir..");
				
					opcion = Integer.parseInt(br.readLine());
					
					switch(opcion) {
						case 1: 
							System.out.println("\nHas seleccionado gestión de usuarios...");
							menuUsuarios();
							break;
						case 2:
							System.out.println("Has seleccionado gestión de productos...");
							menuProductos();
							break;
						case 3:
							System.out.println("Has seleccionado exportar los DATOS...");
							CRUD.exportarUsuarios();
							CRUD.exportarProductos();
							menuPrincipal();
							break;
						case 4:
							System.out.println("Has seleccionado importar los DATOS...");
							CRUD.importarUsuarios();
							CRUD.importarProductos();
							menuPrincipal();
							break;
						case 5:
							System.out.println("Has seleccionado importar datos de la copia de seguridad");
							CRUD.ejecutarScriptMySQL();
							menuPrincipal();
							break;
						case 6:
							System.out.println("Has seleccionado salir...");
							System.out.println("Exportando datos...");
							CRUD.exportarUsuarios();
							CRUD.exportarProductos();
							break;
						default: 
							System.out.println("Debes seleccionar una opción válida.");
							menuPrincipal();
								
					}
			}while(opcion!= 6);
			
		}catch(NumberFormatException | IOException nf) {
			nf.printStackTrace();
		}
		
	}
	public static String leerCadena(String mensaje) {
        System.out.print(mensaje);
        try {
            return new BufferedReader(new InputStreamReader(System.in)).readLine();
        } catch (IOException e) {
            e.printStackTrace();
            return "";
        }
        
    }
	
	public static int leerEntero(String mensaje) throws IOException {
    	System.out.println(mensaje);
		return Integer.parseInt(new BufferedReader(new InputStreamReader(System.in)).readLine());
    	
    }
    public static double leerDouble(String mensaje) throws IOException{
    	System.out.println(mensaje);
    	return Double.parseDouble(new BufferedReader(new InputStreamReader(System.in)).readLine());
    }
}
