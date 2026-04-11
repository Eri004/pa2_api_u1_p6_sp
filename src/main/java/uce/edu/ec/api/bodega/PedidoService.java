package uce.edu.ec.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;


    @ApplicationScoped
    public class PedidoService {

    @Inject
    private NotificadorMail notificador;

    public void registrar(Pedido pedido) {

        // Implementar lógica de registro
        System.out.println("Registrando...");
        System.out.println("Cliente: " + pedido.getCliente());
        System.out.println("Total: " + pedido.getTotal());
        System.out.println("Guardando en base de datos...");
        // Simular envío de correo
        
       // NotificadorMail notificador = new NotificadorMail();  SIN DI
        notificador.enviar(pedido.getCorreo(), "Su pedido ha sido registrado exitosamente ");

        
    }

}
