package uce.edu.ec.api.bodega.impuestos;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ImpuestoIVA implements Impuesto {
    @Override
    public double calcular(double valor) {
        System.out.println("Aplicando impuesto IVA al valor: " + valor * 1.12);
        return valor * 1.12;
    }

}
