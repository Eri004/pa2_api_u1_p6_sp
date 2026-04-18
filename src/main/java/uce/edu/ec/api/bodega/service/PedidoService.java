package uce.edu.ec.api.bodega.service;

import io.quarkus.arc.Unremovable;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import uce.edu.ec.api.bodega.comprobante.ElegirComprobante;
import uce.edu.ec.api.bodega.comprobante.IComprobante;
import uce.edu.ec.api.bodega.modelo.Pedido;
import uce.edu.ec.api.bodega.notificacion.Notificador;
import uce.edu.ec.api.bodega.notificacion.NotificadorSelector;
import uce.edu.ec.api.bodega.pago.PagoStrategy;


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

    @Inject
    private ElegirComprobante elegirComprobante;
    
    
    public void registrar(Pedido pedido, PagoStrategy pagoStrategy) {
         

        // Implementar lógica de registro
        System.out.println("//////////Registrando pedido///////////");
        System.out.println("Cliente: " + pedido.getCliente());
        System.out.println("Total: " + pedido.getTotal());

        //Simular Pago
        pagoStrategy.realizarPago(pedido.getTotal());

        // Generar comprobante
        IComprobante  comprobanteFiltrado= elegirComprobante.seleccionar(pedido.getDestino());
        comprobanteFiltrado.generarComprobante(pedido);

        // Simular envío de correo
        Notificador notificador = selector.seleccionar(pedido.getTotal());
        notificador.enviar(pedido, "Su pedido ha sido registrado con éxito.");

        
    }

}
