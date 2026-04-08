package test;

import entidades.Factura;

public class TestFactura {
    public static void main(String[] args) {

        Factura f = new Factura();
        f.setFecha("02-01-2026");
        f.setMontoConsumo(1500);

        Factura f2 = new Factura("A0015","Juan Perez","08/04/2026",5000);

        System.out.println(f);
        System.out.println(f2);

    }
}