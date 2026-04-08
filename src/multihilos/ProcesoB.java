package multihilos;

public class ProcesoB extends Thread{
    public void saludar(){
        for (int i = 0; i <100 ; i++) {
            System.out.println("Hola Mundo");
            try {
                sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    @Override
    public void run() {
        saludar();
    }
}
