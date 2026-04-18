package uce.edu.ec.api.bodega.notificacion;

import uce.edu.ec.api.bodega.modelo.Pedido;

public interface Notificador {
    void enviar(Pedido  pedido, String mensaje);
}