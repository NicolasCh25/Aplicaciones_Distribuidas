package multihilos;

import javax.xml.transform.Source;
import java.sql.SQLOutput;

public class ProcesoE implements Runnable{
    @Override
    public void run() {
        System.out.println("Nicolás");
        //Nombre del hilo
        System.out.println("Nombre:"+Thread.currentThread().getName());
    }
}
