package uce.edu.ec.api.bodega;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;

import jakarta.inject.Inject;

import uce.edu.ec.api.bodega.modelo.Venta;
import uce.edu.ec.api.bodega.modelo.EstadisticaVentasGlobales;
import uce.edu.ec.api.bodega.modelo.Pedido;
import uce.edu.ec.api.bodega.service.ProcesadorVentaService;
import uce.edu.ec.api.bodega.service.ProcesadorVentaService1;


@QuarkusMain
public class Main {
    public static void main(String[] args) {
        Quarkus.run(App.class, args);

    }

    public static class App implements QuarkusApplication {
        
        // @Inject
        // private ProcesadorVentaServiceTiempo procesadorVentaService;

        @Inject
        private InventarioService inventarioService;

      
       
        @Override
        public int run(String... args) throws Exception {

            Pedido pedido = new Pedido("Producto A", "Mateo", "Miguel", 10.0, "mateo.uce.edu.ec", "593312451");
           this.inventarioService.registrar(pedido);

             


            return 0;
        }
    }
}
