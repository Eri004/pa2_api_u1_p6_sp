package uce.edu.ec.api.bodega;

import io.quarkus.arc.Unremovable;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;


@ApplicationScoped
    public class PedidoService {

// DI por Atributo
   
   
// DI por Constructor
      /*   @Inject
         public PedidoService(NotificadorMail notificador) {
            this.notificador = notificador;
        }S
*/
//DI por Metodo
       /*   @Inject
            public void setNotificador(NotificadorMail notificador) {
                this.notificador = notificador;
            }
    */
    //@Inject
      //  private Notificador notificador;

    @Inject
    private NotificadorSelector selector;

    public void registrar(Pedido pedido) {

        // Implementar lógica de registro
        System.out.println("Registrando...");
        System.out.println("Cliente: " + pedido.getCliente());
        System.out.println("Total: " + pedido.getTotal());
        System.out.println("Guardando en base de datos...");
        // Simular envío de correo
        Notificador notificador = selector.seleccionar(pedido.getTotal());
        notificador.enviar(pedido, "Su pedido ha sido registrado con éxito.");

        
    }

}
