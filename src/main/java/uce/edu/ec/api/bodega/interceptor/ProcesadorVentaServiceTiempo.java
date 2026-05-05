package uce.edu.ec.api.bodega.interceptor;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import uce.edu.ec.api.bodega.modelo.EstadisticaVentasGlobales;
import uce.edu.ec.api.bodega.modelo.TrackingVenta;
import uce.edu.ec.api.bodega.modelo.Venta;

@ApplicationScoped
public class ProcesadorVentaServiceTiempo {

     @Inject
    private EstadisticaVentasGlobales estadisticaVentasGlobales;
    
   
    @MedirTiempo
    public void procesar(Venta venta){
       
        //inicia el venta
        System.out.println("Procesando pedido");
        
            try {
                Thread.sleep(100); // Simula tiempo entre ventas
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        // Registrar venta
        this.estadisticaVentasGlobales.registrarVenta(venta.getTotal());
            System.out.println("Final del pedido");
    }

    @MedirTiempo
    public void reprocesar(Venta venta){
       
        //inicia el venta
        System.out.println("Reprocesamiento");
        
            try {
                Thread.sleep(250); // Simula tiempo entre ventas
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        // Registrar venta
        this.estadisticaVentasGlobales.registrarVenta(venta.getTotal());
            System.out.println("Final del Reproceso");
}
}
