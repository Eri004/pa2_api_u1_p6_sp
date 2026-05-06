package uce.edu.ec.api.bodega.impuestos;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ImpuestoSalidaDivisas implements Impuesto {
    @Override
    public double calcular(double valor) {
        System.out.println("Aplicando impuesto de salida de divisas al valor: " + valor * 1.12);
        return valor * 1.05;
    }

}
