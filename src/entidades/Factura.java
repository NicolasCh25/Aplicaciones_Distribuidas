package entidades;

import lombok.*;


//Estos metodos hacen automatico constructores para poner datos en los objetos
@AllArgsConstructor
@NoArgsConstructor
//Metodo para getter y setter reemplaza
@ToString
public class Factura {
    @Getter private String code;
    @Getter private String cliente;
    @Getter @Setter private String fecha;
    @Getter @Setter private double montoConsumo;

}