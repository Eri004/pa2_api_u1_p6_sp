package uce.edu.ec.api.bodega.extensiones;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class DescuentoIva implements Descuento {

    @Override
    public double aplicar(double valor) {
        System.out.println("Aplicando descuento de IVA al valor: " + valor * 0.15);
        return valor * 0.85;
    }

}
