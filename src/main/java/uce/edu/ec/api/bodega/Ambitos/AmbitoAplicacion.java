package uce.edu.ec.api.bodega.Ambitos;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class AmbitoAplicacion {
    private int contador = 0;

    public int incrementar() {
        return contador++;
    }
    public void setContador(int contador){
        this.contador=contador;
    }
}
