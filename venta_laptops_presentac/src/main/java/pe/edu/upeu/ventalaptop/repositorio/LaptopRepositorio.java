package pe.edu.upeu.ventalaptop.repositorio;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import pe.edu.upeu.ventalaptop.modelo.Laptop;

public class LaptopRepositorio {
    private static final ObservableList<Laptop> laptops = FXCollections.observableArrayList();

    static {
        // Datos de ejemplo
        laptops.add(new Laptop("Dell", "Inspiron 15", 2500.00, 10));
        laptops.add(new Laptop("HP", "Pavilion x360", 2800.00, 5));
        laptops.add(new Laptop("Lenovo", "ThinkPad X1", 3500.00, 3));
    }

    public ObservableList<Laptop> listar() { return laptops; }

    public void agregar(Laptop l) { laptops.add(l); }
}
