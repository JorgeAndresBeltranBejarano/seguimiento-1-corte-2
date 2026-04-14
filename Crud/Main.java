package Crud;
import Crud.Controller.ProductoController;
import Crud.Repository.ProductoRepositoryImpl;
import Crud.Service.ProductoService;
import Crud.View.ProductoView;

public class Main {
    public static void main(String[] args) {
        // Unimos las piezas (Inyección de dependencias)
        ProductoRepositoryImpl repo = new ProductoRepositoryImpl();
        ProductoService service = new ProductoService(repo);
        ProductoView view = new ProductoView();

        new ProductoController(view, service);

        view.setVisible(true);
    }
}