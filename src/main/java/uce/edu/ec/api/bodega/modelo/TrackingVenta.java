package uce.edu.ec.api.bodega.modelo;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.Dependent;

@Dependent

public class TrackingVenta {
    private long tiempoInicio=0;
    private long tiempoFin=0;

    public void iniciar () {
        this.tiempoInicio = System.currentTimeMillis();
    }

    public void finalizar () {
         this.tiempoFin += System.currentTimeMillis();
        long duracion = tiempoFin - this.tiempoInicio;
        System.out.println("Duración de la venta: " + duracion + " ms");
    }



    
}

