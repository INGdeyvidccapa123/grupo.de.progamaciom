package pe.edu.upeu.ventalaptop;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class AsistenciaApplication extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/main_laptop.fxml"));
        Parent parent = loader.load();

        stage.setTitle("Venta de Laptops - JavaFX");
        stage.setScene(new Scene(parent, 900, 600));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}