package principal;

import clases.Inventario;
import clases.Producto;

public class MainInventario {

    public static void main(String[] args) {

        Inventario inv = new Inventario();

        inv.registrarProducto("A001", "Laptop", 1200.50, 5);
        inv.registrarProducto("A002", "Mouse", 25.99, 20);
        inv.registrarProducto("A001", "Laptop", 1200.50, 3); // suma stock

        System.out.println("🔍 Consulta producto A001:");
        Producto p = inv.consultarProducto("A001");
        if (p != null) {
            System.out.println(p);
        } else {
            System.out.println("Producto no encontrado");
        }

        System.out.println(" Inventario completo:");
        inv.mostrarInventario();

        inv.eliminarProducto("A002");

        System.out.println(" Inventario tras eliminar A002:");
        inv.mostrarInventario();
    }
}
