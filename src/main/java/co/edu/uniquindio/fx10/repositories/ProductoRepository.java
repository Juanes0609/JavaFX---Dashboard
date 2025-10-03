package co.edu.uniquindio.fx10.repositories;

import java.util.ArrayList;
import java.util.List;

import co.edu.uniquindio.fx10.model.Producto;

/**
 * Repositorio centralizado para gestionar los productos
 * Singleton para garantizar una única instancia en toda la aplicación
 */
public class ProductoRepository {
    private static ProductoRepository instance;
    private ArrayList<Producto> products;

    private ProductoRepository() {
        products = new ArrayList<>();
        loadDataExample();
    }

    /**
     * Obtiene la instancia única del repositorio
     */
    public static ProductoRepository getInstance() {
        if (instance == null) {
            instance = new ProductoRepository();
        }
        return instance;
    }

    /**
     * Carga algunos productos de ejemplo
     */
    private void loadDataExample() {
        products.add(new Producto("P001", "Laptop Dell", "Laptop Dell Inspiron 15", 1200.00, 10));
        products.add(new Producto("P002", "Mouse Logitech", "Mouse inalámbrico Logitech MX Master", 89.99, 25));
        products.add(new Producto("P003", "Teclado Mecánico", "Teclado mecánico RGB", 150.00, 15));
    }

    /**
     * Obtiene todos los productos
     */
    public ArrayList<Producto> getProducts() {
        return products;
    }

    /**
     * Agrega un nuevo producto
     */
    public void addProduct(Producto product) {
        products.add(product);
    }

    /**
     * Elimina un producto
     */
    public boolean deleteProduct(Producto product) {
        return products.remove(product);
    }

    /**
     * Busca un producto por código
     */
    public Producto searchByCode(String code) {
        return products.stream()
                .filter(p -> p.getCode().equals(code))
                .findFirst()
                .orElse(null);
    }

    /**
     * Obtiene la cantidad de productos
     */
    public int getCantidadProductos() {
        return products.size();
    }
}

