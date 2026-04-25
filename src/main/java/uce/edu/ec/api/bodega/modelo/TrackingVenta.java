package uce.edu.ec.api.bodega.modelo;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.Dependent;
    
@Dependent  

public class TrackingVenta {
    private long tiempoInicio=0;
    private long tiempoFin=0;
    private long tiempoTotalAcumulado= 0;
    private int numeroOperaciones = 0;
    

    public void iniciar () {
        this.tiempoInicio = System.currentTimeMillis();
    }

    public void reiniciar() {
        this.tiempoInicio = 0;
        this.tiempoFin = 0;
        this.tiempoTotalAcumulado = 0;
        this.numeroOperaciones = 0;
    }

    public void finalizar () {
         this.tiempoFin = System.currentTimeMillis();
        long tiempoEjecucion = this.tiempoFin - this.tiempoInicio;
        System.out.println("Duración de la venta: " + tiempoEjecucion + " ms");
    
        this.tiempoTotalAcumulado += tiempoEjecucion;
        this.numeroOperaciones++;
        
        System.out.println("Tiempo ejecución "+ tiempoEjecucion + "ms");

        System.out.println("Tiempo acumulado "+ this.tiempoTotalAcumulado + "ms");
        
        System.out.println("Numero operaciones "+ this.numeroOperaciones + " operaciones");
        
    
    }











    
}

