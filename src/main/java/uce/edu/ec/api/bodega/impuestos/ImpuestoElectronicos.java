package uce.edu.ec.api.bodega.impuestos;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ImpuestoElectronicos implements Impuesto {
    @Override
    public double calcular(double valor) {
        System.out.println("Aplicando impuesto para electrónicos al valor: " + valor * 1.15);
        return valor * 1.15;
    }
    
}
