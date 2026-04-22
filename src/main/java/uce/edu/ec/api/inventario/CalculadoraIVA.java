package uce.edu.ec.api.inventario;

import jakarta.enterprise.context.Dependent;

@Dependent
public class CalculadoraIVA {
  
   public double aplicar(double precio) { return precio * 1.15; } // IVA Ecuador
   
}
