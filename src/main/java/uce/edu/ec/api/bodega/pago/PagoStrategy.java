package uce.edu.ec.api.bodega.pago;

public interface PagoStrategy {
    void realizarPago(double valor);
}
