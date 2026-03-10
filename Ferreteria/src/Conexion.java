import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {
    public static void main(String[] args) {
        try {
            // 1. Cargamos el driver explícitamente
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // 2. Intentamos la conexión
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ferreteria_el_retorno", "root", "");
            System.out.println("¡CONEXIÓN EXITOSA!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}