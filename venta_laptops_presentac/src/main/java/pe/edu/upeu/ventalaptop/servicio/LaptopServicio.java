package pe.edu.upeu.ventalaptop.servicio;

import javafx.collections.ObservableList;
import pe.edu.upeu.ventalaptop.modelo.Laptop;
import pe.edu.upeu.ventalaptop.repositorio.LaptopRepositorio;

public class LaptopServicio {
    private final LaptopRepositorio repo = new LaptopRepositorio();

    public ObservableList<Laptop> obtenerLaptops() { return repo.listar(); }

    public void agregarLaptop(String marca, String modelo, double precio, int stock) {
        repo.agregar(new Laptop(marca, modelo, precio, stock));
    }

    public boolean comprarLaptop(Laptop laptop, int cantidad) {
        if (laptop.getStock() >= cantidad) {
            laptop.setStock(laptop.getStock() - cantidad);
            return true;
        } else {
            return false;
        }
    }
}
