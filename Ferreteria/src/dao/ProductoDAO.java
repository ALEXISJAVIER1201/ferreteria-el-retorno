package dao; // Asegúrate que coincida con tu estructura de carpetas

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProductoDAO {
    // Datos de conexión
    private String url = "jdbc:mysql://localhost:3306/ferreteria_el_retorno";
    private String user = "root";
    private String password = "";

    // Método para conectar
    private Connection conectar() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }

    // 1. INSERTAR (C)
    public void insertar(String nombre, double precio) {
        String sql = "INSERT INTO productos (nombre, precio) VALUES (?, ?)";
        try (Connection con = conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setDouble(2, precio);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 2. CONSULTAR (R)
    public void listar() {
        String sql = "SELECT * FROM productos";
        try (Connection con = conectar(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id") + " - " + rs.getString("nombre") + ": $" + rs.getDouble("precio"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 3. ACTUALIZAR (U)
    public void actualizar(int id, double nuevoPrecio) {
        String sql = "UPDATE productos SET precio = ? WHERE id = ?";
        try (Connection con = conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, nuevoPrecio);
            ps.setInt(2, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 4. ELIMINAR (D)
    public void eliminar(int id) {
        String sql = "DELETE FROM productos WHERE id = ?";
        try (Connection con = conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}