package uce.edu.ec.api.bodega.extensiones;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class DescuentoFamilia implements Descuento {

    @Override
    public double aplicar(double valor) {
        System.out.println("Aplicando descuento de Familia al valor: " + valor * 0.25);
        return valor * 0.75;
    }

}
