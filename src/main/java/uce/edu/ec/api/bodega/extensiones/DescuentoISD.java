package uce.edu.ec.api.bodega.extensiones;

import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
@Priority(2)
public class DescuentoISD implements Descuento {

    @Override
    public double aplicar(double valor) {
        System.out.println("Aplicando descuento de ISD al valor: " + valor * 0.10);
        return valor * 0.90;
    }
}
