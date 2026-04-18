package uce.edu.ec.api.bodega.notificacion;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;


@ApplicationScoped
public class NotificadorSelector {

    @Inject
    private NotificadorMail notificadorMail;
    @Inject
    private NotificadorSMS notificadorSMS;
    @Inject
    private NotificadorWhatsapp notificadorWhatsapp;

    public Notificador seleccionar (double total) {
        if (total > 100) {
            //MAIL
            return notificadorMail;
         
       
        }else if(total < 50){
            //WHATSAPP
            return notificadorWhatsapp;
        }
         else {
            //SMS
            return notificadorSMS;  
        }
    }
}
