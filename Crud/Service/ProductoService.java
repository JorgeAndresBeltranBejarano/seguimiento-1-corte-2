package Crud.Service;
import Crud.Model.Producto;
import Crud.Repository.ProductoRepository;
import java.util.List;

public class ProductoService {
    private final ProductoRepository repository;

    public ProductoService(ProductoRepository repository) {
        this.repository = repository;
    }

    public void crearProducto(int id, String nombre, double precio) throws Exception {
        if (nombre.isEmpty() || precio <= 0) {
            throw new Exception("Datos inválidos: nombre vacío o precio en 0");
        }
        repository.guardar(new Producto(id, nombre, precio));
    }

    public List<Producto> listarProductos() {
        return repository.obtenerTodos();
    }
}