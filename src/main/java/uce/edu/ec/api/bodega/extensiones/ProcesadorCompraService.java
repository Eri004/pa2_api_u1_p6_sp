package uce.edu.ec.api.bodega.extensiones;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Instance;
import jakarta.inject.Inject;


@ApplicationScoped
public class ProcesadorCompraService {

    @Inject
    private Instance<Descuento> descuentos;
    // va a tratar como una lista 

    public void procesar(Compra compra){

        double total = compra.getSubtotal();
        for (Descuento d : descuentos){
            total= d.aplicar(total);
        }

        compra.setTotal(total);
        System.out.println("Compra procesada para el cliente: " + compra.getProducto() + " con total: " + compra.getTotal());

    
    }
}
