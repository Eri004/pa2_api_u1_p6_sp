package uce.edu.ec.api.bodega.pago;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class PagoTarjeta implements PagoStrategy {

    @Override
    public void realizarPago(double valor) {
        // Lógica para realizar pago con tarjeta
        System.out.println("///////////Pantalla con datos Tarjeta/////////////");
        System.out.println("Realizando cobro");  
    }

}
