package uce.edu.ec.api.bodega.extensiones;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Instance;
import jakarta.inject.Inject;
import uce.edu.ec.api.bodega.impuestos.Impuesto;


@ApplicationScoped
public class ProcesadorCompraService {

    @Inject
    private Instance<Descuento> descuentos;
    // va a tratar como una lista 

    @Inject
    private Instance<Impuesto> impuestos;
    


    public void procesar(Compra compra){

        double total = compra.getSubtotal();
        // for (Descuento d : descuentos){
        //     total= d.aplicar(total);
        // }

        for (Impuesto i : impuestos){
            total = i.calcular(total);
        }

        compra.setTotal(total);
        System.out.println("Compra procesada para el cliente: " + compra.getProducto() + " con total: " + compra.getTotal());

    
    }
}
