package uce.edu.ec.api.inventario;

import jakarta.inject.Singleton;

@Singleton
public class AuditoriaInventario {
   private int totalOperaciones = 0;

    public void registrar() { 
        totalOperaciones++;
        System.out.println("Operación de inventario registrada");
        }

    public int getTotal() { return totalOperaciones; }
}
