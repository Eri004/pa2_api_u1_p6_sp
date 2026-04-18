package uce.edu.ec.api.bodega.comprobante;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ElegirComprobante {
  
    @Inject
    private ComprobanteFisico comprobanteFisico;

    @Inject
    private ComprobantePdf comprobantePdf;

    public IComprobante seleccionar(String destino) {
        if (destino == null) {
            return comprobanteFisico;
        } else{
            return comprobantePdf;
    }
    }
    

}
