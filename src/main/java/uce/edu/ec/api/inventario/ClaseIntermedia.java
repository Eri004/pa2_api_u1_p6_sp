package uce.edu.ec.api.inventario;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ClaseIntermedia {
   @Inject 
        InventarioService inventarioService;

     @Inject
     private CalculadoraIVA calculadoraIVA;

       @Inject
       private AuditoriaInventario auditoriaInventario;

      public void procesarProducto(Producto producto) {
      
         //Iva usa dependent porque puede variar en cada inyeccion por productos donde no aplique IVA
         double precioConIVA = calculadoraIVA.aplicar(producto.getPrecio());
         producto.setPrecio(precioConIVA);

         //El inventario es Application porque es uno solo para todo el inventario y es la logica de negocio
         inventarioService.agregar(producto);

         //Uso Singleton aquí porque necesita contar las Operaciones de todo el proyecto y ser un unico Auditor
         auditoriaInventario.registrar();
      }

      public void obtenerTotalOperaciones() {
         System.out.println("Total operaciones de inventario: " + auditoriaInventario.getTotal()); 
      }

      public void listarProductos() {
         System.out.println("Productos en inventario:");
         for (Producto p : inventarioService.listar()) {
             System.out.println(p);
         }
      }



}
