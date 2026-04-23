package uce.edu.ec.api.bodega.modelo;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped

public class EstadisticaVentasGlobales {
    private int totalVentas =0;
    private double montoTotalVendido =0.0;
    
    public void registrarVenta(double totalVentaIndividual) {
        totalVentas++;
        montoTotalVendido += totalVentaIndividual;
    }

    public void mostrarEstadisticasGlobales() {
        System.out.println("//////ESTADÍSTICAS DE VENTAS GLOBALES//////");
        System.out.println("Total de Ventas: " + totalVentas);
        System.out.println("Monto Total Vendido: $" + montoTotalVendido);
    
    }
}
