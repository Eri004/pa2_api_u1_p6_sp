package uce.edu.ec.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Default;


@ApplicationScoped
@Default
public class NotificadorMail implements Notificador {

    @Override
    public void enviar(Pedido pedido, String mensaje) {
        System.out.println("Enviando correo a: " + pedido.getCorreo());
        System.out.println("Mensaje: " + mensaje);
    }
}
