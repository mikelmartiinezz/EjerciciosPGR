package clases;

import java.util.HashMap;

public class Inventario {

    private HashMap<String, Producto> inventario;

    public Inventario() {
        inventario = new HashMap<>();
    }

    // 1. Registrar producto
    public void registrarProducto(String codigo, String nombre, double precio, int cantidad) {
        if (inventario.containsKey(codigo)) {
            inventario.get(codigo).sumarStock(cantidad);
        } else {
            Producto nuevo = new Producto(codigo, nombre, precio, cantidad);
            inventario.put(codigo, nuevo);
        }
    }

    // 2. Consultar producto por código (O(1))
    public Producto consultarProducto(String codigo) {
        return inventario.get(codigo);
    }

    // 3. Eliminar producto por código
    public void eliminarProducto(String codigo) {
        inventario.remove(codigo);
    }

    // 4. Mostrar inventario completo
    public void mostrarInventario() {
        for (Producto p : inventario.values()) {
            System.out.println(p);
        }
    }
}

