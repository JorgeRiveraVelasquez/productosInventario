package gt.prueba.productosinventario.Modelo;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class TipoCambioModelo {
    private String fecha;
    private double referencia;

    public TipoCambioModelo() {
    }

    public TipoCambioModelo(String fecha, double referencia) {
        this.fecha = fecha;
        this.referencia = referencia;
    }
}
