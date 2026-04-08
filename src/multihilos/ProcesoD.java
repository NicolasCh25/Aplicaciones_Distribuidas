package multihilos;

import calculadora.Main;
import calculadora.Ventana;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.stage.Stage;

public class ProcesoD implements Runnable {
    @Override
    public void run() {
        Application.launch(Ventana.class);

    }
}