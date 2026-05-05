package uce.edu.ec.api.bodega.interceptor;

import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@MedirTiempo 
@Interceptor 
public class MedirTiempo_Interceptor {

    @AroundInvoke
    public Object medir(InvocationContext context) throws Exception {

        System.out.println("AntesMetodo-- Iniciando medición de tiempo...");
        long inicio = System.currentTimeMillis();
        
        // Inicia la ejecución del método interceptado
        // Si no se llama a context.proceed(), el método interceptado no se ejecutará
        
        Object resultado =context.proceed();
        
        // Finaliza la ejecución del método interceptado y calcula el tiempo transcurrido

        long fin = System.currentTimeMillis();

        long tiempoTranscurrido = fin - inicio;
        System.out.println("Tiempo transcurrido: " + tiempoTranscurrido + " ms");

        return resultado;

    }
}
