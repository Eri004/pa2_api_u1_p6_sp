package uce.edu.ec.api.bodega.pago;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class PagoEfectivo implements PagoStrategy {

    @Override
    public void realizarPago(double valor) {
        // Lógica para realizar pago en efectivo
        System.out.println("///////////Pantalla/////////////");
        System.out.println("Realizando pago en efectivo ");  
    }

}
