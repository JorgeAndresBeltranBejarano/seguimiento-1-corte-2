package Crud.View;
import javax.swing.*;
import java.awt.*;

public class ProductoView extends JFrame {
    public JTextField txtId = new JTextField(5);
    public JTextField txtNombre = new JTextField(10);
    public JTextField txtPrecio = new JTextField(10);
    public JButton btnGuardar = new JButton("Guardar");
    public JTextArea areaTexto = new JTextArea(10, 30);

    public ProductoView() {
        setTitle("CRUD Productos - SOLID");
        setLayout(new FlowLayout());

        add(new JLabel("ID:")); add(txtId);
        add(new JLabel("Nombre:")); add(txtNombre);
        add(new JLabel("Precio:")); add(txtPrecio);
        add(btnGuardar);
        add(new JScrollPane(areaTexto));

        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}