package co.edu.uniquindio.universidadbases;


import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/co/edu/uniquindio/universidadbases/vistaLogin.fxml"));
            Scene scene = new Scene(loader.load());
            stage.setTitle("Sistema Académico - Inicio de Sesión");
            stage.setScene(scene);
            stage.setResizable(false);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Error al cargar la vista del login");
        }
    }

    public static void main(String[] args) {
        launch();
    }
}
