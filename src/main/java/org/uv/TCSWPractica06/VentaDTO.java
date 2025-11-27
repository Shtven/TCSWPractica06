package org.uv.TCSWPractica06;

import java.util.List;

public class VentaDTO {

    private Long idCliente;
    private List<DetalleVenta> productos;

    public Long getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(Long idCliente) {
        this.idCliente = idCliente;
    }

    public List<DetalleVenta> getProductos() {
        return productos;
    }

    public void setProductos(List<DetalleVenta> productos) {
        this.productos = productos;
    }
}
