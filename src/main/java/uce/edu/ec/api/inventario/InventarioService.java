package uce.edu.ec.api.inventario;

import java.util.ArrayList;
import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class InventarioService {
    
    @Inject
    AlertaStock alertaStock;

    private List<Producto> productos = new ArrayList<>();

    public void agregar(Producto producto) { 
        productos.add(producto); 
    System.out.println("Producto agregado: " + producto);}

    public List<Producto> listar() { return productos; }


}
