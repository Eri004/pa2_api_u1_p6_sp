package uce.edu.ec.api.bodega.notificacion;

import jakarta.enterprise.context.ApplicationScoped;
import uce.edu.ec.api.bodega.modelo.Pedido;

@ApplicationScoped
public class NotificadorWhatsapp implements Notificador {

    @Override
    public void enviar(Pedido pedido, String mensaje) {
        System.out.println("Enviando WhatsApp a: " + pedido.getTelefono());
        System.out.println("Mensaje: " + mensaje);
    }

}
