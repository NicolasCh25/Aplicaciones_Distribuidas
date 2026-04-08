package calculadora;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Ventana extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {

        Parent root = FXMLLoader.load(getClass().getResource("Calculadora.fxml"));

        primaryStage.setTitle("Calculadora Básica");
        primaryStage.setScene(new Scene(root));
        primaryStage.show();
    }
}