package uce.edu.ec.api.bodega.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import uce.edu.ec.api.bodega.modelo.Venta;
import uce.edu.ec.api.bodega.modelo.EstadisticaVentasGlobales;
import uce.edu.ec.api.bodega.modelo.TrackingVenta;

@ApplicationScoped
public class ProcesadorVentaService {


    @Inject
    private EstadisticaVentasGlobales estadisticaVentasGlobales;
    
    @Inject
    private TrackingVenta trackingVenta;

    
    public void procesar(Venta venta){
       
        this.trackingVenta.iniciar();

        //inicia el venta

        System.out.println("Procesando pedido");
        
            try {
                Thread.sleep(100); // Simula tiempo entre ventas
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

        this.trackingVenta.finalizar();

        // Registrar venta

        this.estadisticaVentasGlobales.registrarVenta(venta.getTotal());

     

    }
}
