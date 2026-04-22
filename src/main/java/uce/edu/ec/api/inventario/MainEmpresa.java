package uce.edu.ec.api.inventario;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class MainEmpresa {
    public static void main(String... args) {
     Quarkus.run(StockApp.class,args);
    }

    public static class StockApp implements QuarkusApplication {

        @Inject
        private ClaseIntermedia claseIntermedia;

        @Override
        public int run(String... args) throws Exception {
            
            Producto producto = new Producto("SKU123", "Laptop", 10, 1000.00);

            Producto producto2 = new Producto("SKU456", "Smartphone", 20, 500.00);
            
            claseIntermedia.procesarProducto(producto);
            claseIntermedia.procesarProducto(producto2);

            claseIntermedia.obtenerTotalOperaciones();

            claseIntermedia.listarProductos();

            return 0;

        }
    }
}

