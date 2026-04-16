package uce.edu.ec.api.bodega;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.enterprise.inject.spi.CDI;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {
    public static void main(String[] args) {
        
        Quarkus.run(App.class, args);

    }

    public static class App implements QuarkusApplication {

        // 1. DI

        @Inject
        private PedidoService pedidoService;

        // 2. LookUp
        
        @Override
        public int run(String... args) throws Exception {
             //PedidoService pedidoService = CDI.current().select(PedidoService.class).get();
            PedidoService pedidoService = CDI.current().select(PedidoService.class).get();

            // Caso1
            Pedido pedido = new Pedido("Laptop", "Erick Pazmiño", 1200.00, "erick.pazmino@example.com", "0998765432");
            pedidoService.registrar(pedido);
            // Caso2

            Pedido pedido2 = new Pedido("Mouse", "Erick Pazmiño", 60.00, "erick.pazmino@example.com", "0998765432");
            pedidoService.registrar(pedido2);

            // Caso3
            Pedido pedido3 = new Pedido("Teclado", "Erick Pazmiño", 30.00, "erick.pazmino@example.com", "0998765432");
            pedidoService.registrar(pedido3);

            return 0;
        }
    }
}
