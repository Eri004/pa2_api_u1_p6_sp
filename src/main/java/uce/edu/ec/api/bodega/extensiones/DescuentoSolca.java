package uce.edu.ec.api.bodega.extensiones;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class DescuentoSolca implements Descuento {

    @Override
    public double aplicar(double valor) {
        System.out.println("Aplicando descuento de SOLCA al valor: " + valor * 0.2);
        return valor * 0.80;
    }

}
