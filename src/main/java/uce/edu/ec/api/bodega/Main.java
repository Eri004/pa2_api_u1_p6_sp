package uce.edu.ec.api.bodega;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;

import jakarta.inject.Inject;
import uce.edu.ec.api.bodega.Ambitos.AmbitoAplicacion;
import uce.edu.ec.api.bodega.Ambitos.AmbitoInject;
import uce.edu.ec.api.bodega.Ambitos.AmbitoRequest;
import uce.edu.ec.api.bodega.Ambitos.AmbitoSingleton;
import uce.edu.ec.api.bodega.Ambitos.ClaseIntermedia;
import uce.edu.ec.api.bodega.modelo.Venta;
import uce.edu.ec.api.bodega.modelo.EstadisticaVentasGlobales;
import uce.edu.ec.api.bodega.service.ProcesadorVentaService;


@QuarkusMain
public class Main {
    public static void main(String[] args) {
        Quarkus.run(App.class, args);

    }

    public static class App implements QuarkusApplication {
        
        @Inject
        private ProcesadorVentaService procesadorVentaService;
        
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


            this.estadisticaVentasGlobales.mostrarEstadisticasGlobales();

            return 0;
        }
    }
}
