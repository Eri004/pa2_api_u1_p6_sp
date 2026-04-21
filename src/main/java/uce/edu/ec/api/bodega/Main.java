package uce.edu.ec.api.bodega;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;

import jakarta.inject.Inject;
import uce.edu.ec.api.bodega.Ambitos.AmbitoAplicacion;
import uce.edu.ec.api.bodega.Ambitos.AmbitoInject;
import uce.edu.ec.api.bodega.Ambitos.AmbitoRequest;
import uce.edu.ec.api.bodega.Ambitos.AmbitoSingleton;
import uce.edu.ec.api.bodega.Ambitos.ClaseIntermedia;


@QuarkusMain
public class Main {
    public static void main(String[] args) {
        Quarkus.run(App.class, args);

    }

    public static class App implements QuarkusApplication {
        
        @Inject
        private AmbitoAplicacion ambitoAplicacion;

        @Inject
        private ClaseIntermedia claseIntermedia;

        // @Inject
        // private AmbitoRequest ambitoRequest;

        @Inject
        private AmbitoInject ambitoInject;

        @Inject
        private AmbitoSingleton ambitoSingleton;
       
        @Override
        public int run(String... args) throws Exception {
           
            //ApplicationScoped
                System.out.println( "//////AMBITO APLICACION//////");
                this.ambitoAplicacion.incrementar();
                 this.ambitoAplicacion.incrementar();
                  int valor= this.ambitoAplicacion.incrementar();
                  System.out.println("Valor del contador: " + valor);
                  this.claseIntermedia.imprimirObjetoValor(); 

            // RequestScoped
                // System.out.println( "//////AMBITO REQUEST//////");
                // System.out.println( this.ambitoRequest.incrementar());
                // System.out.println( this.ambitoRequest.incrementar());
                // System.out.println( this.ambitoRequest.incrementar());


            //Dependent
                System.out.println( "//////AMBITO DEPENDENT//////");
                System.out.println( this.ambitoInject.incrementar());
                System.out.println( this.ambitoInject.incrementar());
                System.out.println( this.ambitoInject.incrementar()); 
                this.claseIntermedia.imprimirObjetoValorInject();     
                
            //Singleton
                System.out.println( "//////AMBITO SINGLETON//////");
                 System.out.println( this.ambitoSingleton.incrementar());
                System.out.println( this.ambitoSingleton.incrementar());
                System.out.println( this.ambitoSingleton.incrementar());  
                this.claseIntermedia.imprimirObjetoValorSingleton();  
                    

            return 0;
        }
    }
}
