package Crud.Controller;
import Crud.View.ProductoView;
import Crud.Service.ProductoService;

import javax.swing.*;

public class ProductoController {
    private ProductoView view;
    private ProductoService service;

    public ProductoController(ProductoView view, ProductoService service) {
        this.view = view;
        this.service = service;

        // Escuchar el botón guardar
        this.view.btnGuardar.addActionListener(e -> {
            try {
                int id = Integer.parseInt(view.txtId.getText());
                String nom = view.txtNombre.getText();
                double pre = Double.parseDouble(view.txtPrecio.getText());

                service.crearProducto(id, nom, pre);
                actualizarLista();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(view, "Error: " + ex.getMessage());
            }
        });
    }

    private void actualizarLista() {
        view.areaTexto.setText("");
        service.listarProductos().forEach(p -> {
            view.areaTexto.append(p.getNombre() + " - $" + p.getPrecio() + "\n");
        });
    }
}