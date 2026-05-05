package uce.edu.ec.api.bodega.ambitos;

import jakarta.inject.Singleton;

@Singleton
public class AmbitoSingleton {
    private int contador = 0;

    public int incrementar() {
        return contador++;
    }
}
