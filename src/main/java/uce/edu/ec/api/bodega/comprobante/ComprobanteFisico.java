package uce.edu.ec.api.bodega.comprobante;

import jakarta.enterprise.context.ApplicationScoped;
import uce.edu.ec.api.bodega.modelo.Pedido;

@ApplicationScoped
public class ComprobanteFisico implements IComprobante {

    @Override
    public void generarComprobante(Pedido pedido) {
        // Lógica para generar comprobante en formato físico
        
        System.out.println("Generando comprobante físico para el pedido de " + pedido.getCliente());
    }

}
