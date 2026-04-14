package Crud.Repository;
import Crud.Model.Producto;
import java.util.ArrayList;
import java.util.List;

public class ProductoRepositoryImpl implements ProductoRepository {
    private List<Producto> baseDeDatos = new ArrayList<>();

    @Override
    public void guardar(Producto p) { baseDeDatos.add(p); }

    @Override
    public List<Producto> obtenerTodos() { return baseDeDatos; }

    @Override
    public void actualizar(Producto p) {
        // Lógica para buscar por ID y actualizar
    }

    @Override
    public void eliminar(int id) {
        baseDeDatos.removeIf(p -> p.getId() == id);
    }
}