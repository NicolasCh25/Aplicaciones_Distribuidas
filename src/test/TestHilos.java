package test;

import multihilos.ProcesoB;
import multihilos.ProcesoA;
import multihilos.ProcesoC;
import multihilos.ProcesoD;


public class TestHilos {
    static void main(String[] args) {

        //crear hilo desde clase
        ProcesoA pa=new ProcesoA();
        ProcesoB pb=new ProcesoB();
        ProcesoC pc=new ProcesoC(4);

        //crear hilo desde interface
        Thread proceso4 =new Thread(new ProcesoD());
        Thread proceso5 =new Thread(new Thread());
        Thread proceso6=new Thread(new Thread());

//        pc.dividir(4);
//        pa.imprimir();
//        pb.saludar();
        pc.start();
        pb.start();
        pa.start();
        proceso4.start();
        proceso5.start();
        proceso6.start();

    }
}
