package uce.edu.ec.api.bodega.notificacion;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Default;
import uce.edu.ec.api.bodega.modelo.Pedido;


@ApplicationScoped
@Default
public class NotificadorMail implements Notificador {

    @Override
    public void enviar(Pedido pedido, String mensaje) {
        System.out.println("Enviando correo a: " + pedido.getCorreo());
        System.out.println("Mensaje: " + mensaje);
    }
}
