package pe.edu.upeu.ventalaptop.control;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import pe.edu.upeu.ventalaptop.modelo.Laptop;
import pe.edu.upeu.ventalaptop.servicio.LaptopServicio;

public class LaptopController {

    @FXML private TextField txtMarca;
    @FXML private TextField txtModelo;
    @FXML private TextField txtPrecio;
    @FXML private TextField txtStock;

    @FXML private TableView<Laptop> tablaLaptops;
    @FXML private TableColumn<Laptop, String> colMarca;
    @FXML private TableColumn<Laptop, String> colModelo;
    @FXML private TableColumn<Laptop, Double> colPrecio;
    @FXML private TableColumn<Laptop, Integer> colStock;

    @FXML private TextField txtCantidad;
    @FXML private Button btnComprar;
    @FXML private Label lblMensaje;

    private final LaptopServicio servicio = new LaptopServicio();

    @FXML
    public void initialize() {
        colMarca.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getMarca()));
        colModelo.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getModelo()));
        colPrecio.setCellValueFactory(cell -> new javafx.beans.property.SimpleObjectProperty<>(cell.getValue().getPrecio()));
        colStock.setCellValueFactory(cell -> new javafx.beans.property.SimpleObjectProperty<>(cell.getValue().getStock()));

        tablaLaptops.setItems(servicio.obtenerLaptops());
        tablaLaptops.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);
        tablaLaptops.getSelectionModel().selectedItemProperty().addListener((obs, oldS, newS) -> {
            btnComprar.setDisable(newS == null);
        });
        btnComprar.setDisable(true);
    }

    @FXML
    private void agregarLaptop() {
        try {
            String marca = txtMarca.getText().trim();
            String modelo = txtModelo.getText().trim();
            double precio = Double.parseDouble(txtPrecio.getText().trim());
            int stock = Integer.parseInt(txtStock.getText().trim());
            if (marca.isEmpty() || modelo.isEmpty()) {
                mostrar("Marca y modelo no pueden estar vacíos");
                return;
            }
            servicio.agregarLaptop(marca, modelo, precio, stock);
            txtMarca.clear(); txtModelo.clear(); txtPrecio.clear(); txtStock.clear();
            mostrar("Laptop agregada");
        } catch (Exception e) {
            mostrar("Error al agregar. Verifique los datos.");
        }
    }

    @FXML
    private void comprarSeleccionado() {
        Laptop seleccionado = tablaLaptops.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrar("Seleccione una laptop de la tabla");
            return;
        }
        try {
            int cantidad = Integer.parseInt(txtCantidad.getText().trim());
            if (cantidad <= 0) { mostrar("Ingrese una cantidad válida"); return; }
            boolean ok = servicio.comprarLaptop(seleccionado, cantidad);
            if (ok) {
                tablaLaptops.refresh();
                mostrar("Compra realizada: " + cantidad + " unidad(es) de " + seleccionado.getMarca() + " " + seleccionado.getModelo());
            } else {
                mostrar("Stock insuficiente. Stock actual: " + seleccionado.getStock());
            }
        } catch (NumberFormatException e) {
            mostrar("Cantidad inválida");
        }
    }

    private void mostrar(String msg) {
        lblMensaje.setText(msg);
    }
}
