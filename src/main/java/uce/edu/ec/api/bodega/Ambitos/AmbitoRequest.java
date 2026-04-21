package uce.edu.ec.api.bodega.Ambitos;

import jakarta.enterprise.context.RequestScoped;

@RequestScoped
public class AmbitoRequest {

    private int contador = 0;

    public int incrementar() {
        return contador++;
    }
}
