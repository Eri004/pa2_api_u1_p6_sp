package uce.edu.ec.api.bodega.comprobante;

import jakarta.enterprise.context.ApplicationScoped;
import uce.edu.ec.api.bodega.modelo.Pedido;

@ApplicationScoped
public class ComprobantePdf implements IComprobante {

    @Override
    public void generarComprobante(Pedido pedido) {
        // Lógica para generar comprobante en formato PDF
        
        System.out.println("Generando comprobante PDF para el pedido de " + pedido.getCliente());
    }

}
