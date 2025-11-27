/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.uv.TCSWPractica06;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

/**
 *
 * @author gdemg
 */
@Embeddable
public class DetalleVentaId implements Serializable {

    @Column(name = "idventa")
    private Long idVenta;

    @Column(name = "idproducto")
    private Long idProducto;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DetalleVentaId)) return false;
        DetalleVentaId that = (DetalleVentaId) o;
        return Objects.equals(idVenta, that.idVenta) &&
                Objects.equals(idProducto, that.idProducto);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idVenta, idProducto);
    }

    public DetalleVentaId() {}

    public DetalleVentaId(Long idVenta, Long idProducto) {
        this.idVenta = idVenta;
        this.idProducto = idProducto;
    }

    public Long getIdVenta() { return idVenta; }
    public void setIdVenta(Long idVenta) { this.idVenta = idVenta; }

    public Long getIdProducto() { return idProducto; }
    public void setIdProducto(Long idProducto) { this.idProducto = idProducto; }
}
