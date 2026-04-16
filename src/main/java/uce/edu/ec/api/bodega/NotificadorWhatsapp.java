package uce.edu.ec.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class NotificadorWhatsapp implements Notificador {

    @Override
    public void enviar(Pedido pedido, String mensaje) {
        System.out.println("Enviando WhatsApp a: " + pedido.getTelefono());
        System.out.println("Mensaje: " + mensaje);
    }

}
