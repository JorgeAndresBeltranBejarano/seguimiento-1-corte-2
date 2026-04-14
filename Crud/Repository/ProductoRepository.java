package Crud.Repository;
import Crud.Model.Producto;
import java.util.List;

public interface ProductoRepository {
    void guardar(Producto producto);
    List<Producto> obtenerTodos();
    void actualizar(Producto producto);
    void eliminar(int id);
}