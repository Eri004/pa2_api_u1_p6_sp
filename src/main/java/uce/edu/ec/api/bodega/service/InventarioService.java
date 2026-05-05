package uce.edu.ec.api.bodega.service;

import jakarta.enterprise.context.ApplicationScoped;
import uce.edu.ec.api.bodega.interceptor.MedirTiempo;
import uce.edu.ec.api.bodega.modelo.Pedido;

@ApplicationScoped
public class InventarioService {

    @MedirTiempo
    public void registrar (Pedido pedido) {
        System.out.println("Registrando pedido en inventario: ");
        
         try {
            Thread.sleep(500); // Simula tiempo de procesamiento
        } catch (InterruptedException e) {
            e.printStackTrace();    

    }
    //medir 500ms con interceptor y usar en main
    }
}
