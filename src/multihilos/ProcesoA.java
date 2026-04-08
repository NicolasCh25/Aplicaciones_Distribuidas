package multihilos;

public class ProcesoA extends Thread {
    public void imprimir(){
        for (int i = 0; i < 100; i++) {
            for (int j = 0; j < 100; j++) {
                System.out.printf("*");
                try {
                    sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

            }
            System.out.printf("");

        }
    }

    @Override
    public void run() {
        imprimir();
    }
}
