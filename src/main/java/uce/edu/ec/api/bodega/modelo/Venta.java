package uce.edu.ec.api.bodega.modelo;

public class Venta {
    private String cliente;
    private double total;

    // Constructor
    public Venta(String cliente, double total) {
        this.cliente = cliente;
        this.total = total;
    }

    // Getters and Setters
    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }   
}
