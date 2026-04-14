package uce.edu.ec.api.bodega;

public class Pedido {
    private String producto;
    private String cliente;
    private double total;
    private String correo;
    private String telefono;

    public Pedido() {
    
    }

    public Pedido(String producto, String cliente, double total,
         String correo,String telefono) {
        this.producto = producto;
        this.cliente = cliente;
        this.total = total;
        this.correo = correo;
        this.telefono = telefono;
    }

    //etters y setters generados por el increible autor
    public String getProducto() {
        return producto;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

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

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

}
