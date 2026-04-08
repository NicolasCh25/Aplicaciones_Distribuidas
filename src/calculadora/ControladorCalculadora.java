package calculadora;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import java.lang.classfile.constantpool.DoubleEntry;
public class ControladorCalculadora {
    @FXML private TextField txtN1;
    @FXML private TextField txtN2;
    @FXML private Label lblresultado;
    private ModeloCalculadora modelo=new ModeloCalculadora();
    @FXML
    private void suma() {
        double n1 = Double.parseDouble(txtN1.getText());
        double n2 = Double.parseDouble(txtN2.getText());
        double res=modelo.sumar(n1,n2);
        lblresultado.setText("Resultado: " +res);
    }
    @FXML
    private void resta() {
        double n1 = Double.parseDouble(txtN1.getText());
        double n2 = Double.parseDouble(txtN2.getText());
        double res= modelo.restar(n1,n2);
        lblresultado.setText("Resultado: " +res);
    }
    @FXML
    private void multiplicar(){
        double n1=Double.parseDouble(txtN1.getText());
        double n2=Double.parseDouble((txtN2.getText()));
        double res=modelo.multiplicar(n1,n2);
        lblresultado.setText("Resultado: "+res);
    }
    @FXML
    private void dividir() {
        double n1 = Double.parseDouble(txtN1.getText());
        double n2 = Double.parseDouble(txtN2.getText());
        double res = modelo.dividir(n1, n2);
        lblresultado.setText("Resultado: "+ res);
    }
}
