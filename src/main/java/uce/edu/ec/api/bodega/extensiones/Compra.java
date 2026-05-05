package uce.edu.ec.api.bodega.extensiones;

public class Compra {

	
	private String cliente;
	private double subtotal;
	private double total;

	public Compra() {
	}

	public Compra(String cliente, double subtotal, double total) {
	
		this.cliente = cliente;
		this.subtotal = subtotal;
		this.total = total;
	}

	public String getProducto() {
		return cliente;
	}

	public void setProducto(String cliente) {
		this.cliente = cliente;
	}

	public double getSubtotal() {
		return subtotal;
	}

	public void setSubtotal(double subtotal) {
		this.subtotal = subtotal;
	}
	public double getTotal() {
		return total;
	}
	public void setTotal(double total) {
		this.total = total;
	}

}
