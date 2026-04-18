package uce.edu.ec.api.bodega.comprobante;

import uce.edu.ec.api.bodega.modelo.Pedido;

public interface IComprobante {
        void generarComprobante(Pedido pedido);
        
}
