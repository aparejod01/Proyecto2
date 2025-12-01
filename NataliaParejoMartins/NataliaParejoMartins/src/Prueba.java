import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Prueba {

    public static void main(String[] args) throws NumberFormatException, IOException {
        menu();
    }

    public static void mostrarUsuarios() {
        try {
            Class.forName("com.mysql.jdbc.Driver");
            Connection conexion = DriverManager.getConnection("jdbc:mysql://localhost/allMyProducts", "root", "");
            Statement sentencia = conexion.createStatement();
            String sql = "SELECT * FROM USUARIOS";
            ResultSet resul = sentencia.executeQuery(sql);

            while (resul.next()) {
                System.out.printf("%s, %s, %s, %s, %d%n",
                        resul.getString(1),
                        resul.getString(2),
                        resul.getString(3),
                        resul.getString(3),
                        resul.getInt(4)
                );
            }

            resul.close();
            sentencia.close();
            conexion.close();

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }
    
    
    public static void insertarUsuario(String dni, String nombre, String email, String contrasena, double reputacion) {
        try {
            if (!existeUsuario(dni)) {
                Class.forName("com.mysql.jdbc.Driver");
                Connection conexion = DriverManager.getConnection("jdbc:mysql://localhost/allMyProducts", "root", "");

                String sql = String.format(
                        "INSERT INTO USUARIOS (dni_usuario, nombre, email, contrasena, reputacion) "
                                + "VALUES ('%s', '%s', '%s', '%s', '%d')",
                        dni, nombre, email, contrasena, reputacion);

                Statement sentencia = conexion.createStatement();
                int filas = sentencia.executeUpdate(sql);
                System.out.printf("Filas afectadas: %d%n", filas);

                sentencia.close();
                conexion.close();
            } else {
                System.out.println("El usuario con ese DNI ya existe.");
            }

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }

    public static boolean existeUsuario(String dni) {
        try {
            Class.forName("com.mysql.jdbc.Driver");
            Connection conexion = DriverManager.getConnection("jdbc:mysql://localhost/allMyProducts", "root", "");

            String sql = "SELECT COUNT(*) FROM USUARIOS WHERE dni_usuario = '" + dni + "'";
            Statement sentencia = conexion.createStatement();
            ResultSet resul = sentencia.executeQuery(sql);

            if (resul.next() && resul.getInt(1) > 0) return true;

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public static void borrarUsuario(String dni) {
        try {
            if (existeUsuario(dni)) {
                Class.forName("com.mysql.jdbc.Driver");
                Connection conexion = DriverManager.getConnection("jdbc:mysql://localhost/allMyProducts", "root", "");

                String sql = "DELETE FROM USUARIOS WHERE dni_usuario = '" + dni + "'";
                Statement sentencia = conexion.createStatement();
                int filas = sentencia.executeUpdate(sql);

                System.out.printf("Filas afectadas: %d%n", filas);

                sentencia.close();
                conexion.close();

            } else {
                System.out.println("El usuario no existe");
            }

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }


    public static void actualizarUsuario(String dni, String campoModificar, String nuevoValor) {
        try {
            if (existeUsuario(dni)) {
                Class.forName("com.mysql.jdbc.Driver");
                Connection conexion = DriverManager.getConnection("jdbc:mysql://localhost/allMyProducts", "root", "");

                String sql = "UPDATE USUARIOS SET " + campoModificar + " = '" + nuevoValor +
                        "' WHERE dni_usuario = '" + dni + "'";

                Statement sentencia = conexion.createStatement();
                int filas = sentencia.executeUpdate(sql);

                System.out.printf("Filas afectadas: %d%n", filas);

                sentencia.close();
                conexion.close();
            } else {
                System.out.println("El usuario no existe");
            }

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }

    public static void ejecutarScriptMySQL() {
        File scriptFile = new File("./script_bd_products.sql");
        System.out.println("\nFichero de consulta : " + scriptFile.getName());
        System.out.println("Convirtiendo el fichero a cadena...");

        BufferedReader entrada = null;

        try {
            entrada = new BufferedReader(new FileReader(scriptFile));
        } catch (FileNotFoundException e) {
            System.out.println("ERROR: FILE NO ENCONTRADO " + e.getMessage());
        }

        String linea;
        StringBuilder stringBuilder = new StringBuilder();
        String salto = System.getProperty("line.separator");

        try {
            while ((linea = entrada.readLine()) != null) {
                stringBuilder.append(linea).append(salto);
            }
        } catch (IOException e) {
            System.out.println("ERROR AL LEER: " + e.getMessage());
        }

        String consulta = stringBuilder.toString();
        System.out.println(consulta);

        try {
            Class.forName("com.mysql.jdbc.Driver");
            Connection conexion = DriverManager.getConnection(
                    "jdbc:mysql://localhost/?allowMultiQueries=true", "root", ""
            );
            Statement sents = conexion.createStatement();
            int res = sents.executeUpdate(consulta);
            System.out.println("Script ejecutado con éxito, res = " + res);

            sents.close();
            conexion.close();

        } catch (SQLException | ClassNotFoundException e) {
            System.out.println("ERROR AL EJECUTAR EL SCRIPT: " + e.getMessage());
        }
    }

    public static void menu() throws NumberFormatException, IOException {
        int opcion = 0;

        do {
            try {
                System.out.println("\nMenú: \n"
                        + "1: Mostrar usuarios\n"
                        + "2: Insertar usuario\n"
                        + "3: Borrar usuario\n"
                        + "4: Actualizar usuario\n"
                        + "5: Reestablecer base de datos\n"
                        + "0: Salir");

                opcion = Integer.parseInt(new BufferedReader(new InputStreamReader(System.in)).readLine());

                switch (opcion) {
                    case 1:
                        mostrarUsuarios();
                        break;
                    case 2:
                    	String dni = leerCadena("Introduce un dni:");
                    	String nombre = leerCadena("Introduce un nombre completo:");
                    	//expresion regular para controlar el formato del email y la contraseñas
                    	String email = leerCadena("Introduce un email:");
                    	String contrasena = leerCadena("Introduce una contraseña:");
                    	double reputacion = leerDouble("Introduce la reputación");
                        insertarUsuario(dni, nombre, email, contrasena, reputacion);
                        break;
                    case 3:
                        borrarUsuario("99999999Z");
                        break;
                    case 4:
                        dni = leerCadena("Introduce DNI:");
                        String campo = leerCadena("Campo a modificar:");
                        String valor = leerCadena("Nuevo valor:");
                        actualizarUsuario(dni, campo, valor);
                        break;
                    case 5:
                        ejecutarScriptMySQL();
                        break;
                    case 0:
                        System.out.println("Saliendo...");
                        break;
                    default:
                        System.out.println("Opción no válida.");
                }

            } catch (NumberFormatException nf) {
                nf.printStackTrace();
            }

        } while (opcion != 0);
    }

    // -------------------------------------------------------------------------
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
    
    

