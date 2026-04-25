package uce.edu.ec.api.bodega;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;

import jakarta.inject.Inject;

import uce.edu.ec.api.bodega.modelo.Venta;
import uce.edu.ec.api.bodega.modelo.EstadisticaVentasGlobales;
import uce.edu.ec.api.bodega.service.ProcesadorVentaService;
import uce.edu.ec.api.bodega.service.ProcesadorVentaService1;


@QuarkusMain
public class Main {
    public static void main(String[] args) {
        Quarkus.run(App.class, args);

    }

    public static class App implements QuarkusApplication {
        
        @Inject
        private ProcesadorVentaService procesadorVentaService;

        @Inject 
        private ProcesadorVentaService1 procesadorVentaServiceCopia;
        
        @Inject
        private ProcesadorVentaServiceEnlinea procesadorVentaServiceEnlinea;

       @Inject
       private EstadisticaVentasGlobales estadisticaVentasGlobales;
       
        @Override
        public int run(String... args) throws Exception {

            Venta venta = new Venta("Erick", 100.0);
            this.procesadorVentaService.procesar(venta);      
            
        Venta venta2 = new Venta("Maria", 150.0);
            this.procesadorVentaService.procesar(venta2);

            Venta venta3 = new Venta("Juan", 200.0);
            this.procesadorVentaService.procesar(venta3);
          

            Venta venta4 = new Venta("Micaela", 700.0);
            this.procesadorVentaServiceCopia.procesar(venta4);

             Venta venta5 = new Venta("Shallan", 50.0);
            this.procesadorVentaServiceCopia.procesar(venta5);

            Venta venta6 = new Venta("Kaladin", 300.0);
            this.procesadorVentaServiceCopia.procesar(venta6);

            Venta venta7 = new Venta("Dalinar", 400.0);
            this.procesadorVentaServiceCopia.procesar(venta7);


            Venta venta8 = new Venta("Adolin", 250.0);  
            this.procesadorVentaServiceEnlinea.procesar(venta8);

            Venta venta9 = new Venta("Renarin", 350.0);
            this.procesadorVentaServiceEnlinea.procesar(venta9);

            Venta venta10 = new Venta("Navani", 450.0);
            this.procesadorVentaServiceEnlinea.procesar(venta10);
            


            this.estadisticaVentasGlobales.mostrarEstadisticasGlobales();

            return 0;
        }
    }
}
