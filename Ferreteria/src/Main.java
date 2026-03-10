import dao.ProductoDAO;

public class Main {
    public static void main(String[] args) {
        ProductoDAO miDao = new ProductoDAO();

        // 1. Probamos insertar
        miDao.insertar("Taladro", 150.50);

        // 2. Probamos listar
        System.out.println("Lista de productos:");
        miDao.listar();
    }
}