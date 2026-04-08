package multihilos;

import java.time.LocalDateTime;

//crear un hilo que muestre en consola en bucle la fecha y hora del sistema
public class ProcesoF implements Runnable{

    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println(LocalDateTime.now());
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                break;
            }
            for (int j = 0; j < 10; j++) {
                System.out.println(LocalDateTime.now());
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    break;
                }

            }
        }
    }

}

