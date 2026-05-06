package uce.edu.ec.api.bodega;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;

import jakarta.inject.Inject;

import uce.edu.ec.api.bodega.extensiones.Compra;
import uce.edu.ec.api.bodega.extensiones.ProcesadorCompraService;



@QuarkusMain
public class Main {
    public static void main(String[] args) {
        Quarkus.run(App.class, args);

    }

    public static class App implements QuarkusApplication {
        
        @Inject
        private ProcesadorCompraService procesadorCompraService;



      
       
        @Override
        public int run(String... args) throws Exception {

            Compra c1= new Compra("Erick", 100.0, 0.0);
            System.out.println("Subtotal de la compra: " + c1.getSubtotal());
            this.procesadorCompraService.procesar(c1);

            



             


            return 0;
        }
    }
}
