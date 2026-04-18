package uce.edu.ec.api.bodega;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.enterprise.inject.spi.CDI;
import jakarta.inject.Inject;
import uce.edu.ec.api.bodega.comprobante.ComprobanteFisico;
import uce.edu.ec.api.bodega.comprobante.ComprobantePdf;
import uce.edu.ec.api.bodega.modelo.Pedido;
import uce.edu.ec.api.bodega.pago.PagoEfectivo;
import uce.edu.ec.api.bodega.pago.PagoTarjeta;
import uce.edu.ec.api.bodega.service.PedidoService;

@QuarkusMain
public class Main {
    public static void main(String[] args) {
        
        Quarkus.run(App.class, args);

    }

    public static class App implements QuarkusApplication {

        // 1. DI

        @Inject
        private PedidoService pedidoService;

        @Inject
        private PagoTarjeta pagoTarjeta;

        @Inject
        private PagoEfectivo pagoEfectivo;
       
        
        
        @Override
        public int run(String... args) throws Exception {
           
            // Caso1
            Pedido pedido = new Pedido("Laptop", "Erick Pazmiño","Novicompu", 1200.00, "erick.pazmino@example.com", "0998765432");
            this.pedidoService.registrar(pedido,pagoEfectivo);
            // Caso2

            Pedido pedido2 = new Pedido("Mouse", "Erick Pazmiño",null, 60.00, "erick.pazmino@example.com", "0998765432");
            this.pedidoService.registrar(pedido2,pagoTarjeta);

            // // Caso3
            // Pedido pedido3 = new Pedido("Teclado", "Erick Pazmiño", 30.00, "erick.pazmino@example.com", "0998765432");
            // pedidoService.registrar(pedido3);

            return 0;
        }
    }
}
