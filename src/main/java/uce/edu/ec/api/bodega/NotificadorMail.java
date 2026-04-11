package uce.edu.ec.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class NotificadorMail {
    public void enviar(String correo, String mensaje) {
        System.out.println("Enviando correo a: " + correo);
        System.out.println("Mensaje: " + mensaje);
    }
}
