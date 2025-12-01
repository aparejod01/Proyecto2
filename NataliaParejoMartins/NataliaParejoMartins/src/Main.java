import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
	
	private static int opcion = 0;
	
	static CRUD crud = new CRUD();
	
	public static void main(String[] args) {
	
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
							//recoger los datos del usuario a actualizar
							crud.actualizarUsuario(null);
							break;
						case 5:
							System.out.println("Has seleccionado salir...");
							break;
							
				}
			}while(opcion!= 5);
		}catch(NumberFormatException | IOException nf) {
			nf.printStackTrace();
		}
		
	}
	
	public static void menuProductos() {
		try {
			do {
				System.out.println("\n---- MENÚ PRODUCTOS---- \n"
						+ "Selecciona una opción: \n"
						+ "1. Listar productos. \n"
						+ "2. Añadir productos. \n"
						+ "3. Eliminar productos. \n"
						+ "4. Actualizar productos. \n"
						+ "5. Salir.");
			}while(opcion!= 5);
		}catch(NumberFormatException nf) {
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
						+ "5. Salir.");
					opcion = Integer.parseInt(br.readLine());
					switch(opcion) {
						case 1: 
							System.out.println("\nHas seleccionado gestión de usuarios...");
							menuUsuarios();
							opcion = Integer.parseInt(br.readLine());
						switch(opcion) {
							case 1:
								System.out.println("Has seleccionado gestión de productos...");
								menuProductos();
								break;
							case 2:
								System.out.println("Has seleccionado exportar datos...");
								//metodo de exportar
								break;
							case 3:
								System.out.println("Has seleccionado importar datos...");
								//metodo de importar
								break;
							case 4:
								System.out.println("Has seleccionado salir...");
								break;
								
						}
					}
			}while(opcion!= 4);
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
