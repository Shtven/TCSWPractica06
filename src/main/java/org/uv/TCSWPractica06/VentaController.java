/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/springframework/RestController.java to edit this template
 */
package org.uv.TCSWPractica06;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

/**
 *
 * @author gdemg
 */
@RestController
@RequestMapping("/venta")
public class VentaController {

    @Autowired
    private VentaRepository ventaRepository;
    @Autowired
    private ClienteRepository clienteRepository;
    @Autowired
    private ProductoRepository productoRepository;

    @GetMapping
    public ResponseEntity<List<Venta>> list() {
        List<Venta> ventas = (List<Venta>) ventaRepository.findAll();
        return ResponseEntity.ok(ventas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Venta> get(@PathVariable Long id) {
        return ventaRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Venta> put(@PathVariable Long id, @RequestBody VentaDTO input) {
        Optional<Venta> venta = ventaRepository.findById(id);
        if (venta.isPresent()) {
            Optional<Cliente> clienteOptional = clienteRepository.findById(input.getIdCliente());
            if(clienteOptional.isPresent()) {
                venta.get().setCliente(clienteOptional.get());
            }
            venta.get().setFecha(LocalDate.now());
            venta.get().setDetalles(input.getProductos());
            double total = 0.0;
            for (DetalleVenta det: input.getProductos()){
                total += det.getCantidad() * det.getPrecio();
            }

            venta.get().setMontoTotal(total);
            ventaRepository.save(venta.get());
            return ResponseEntity.ok(venta.get());
        }else{
            return null;
        }
    }


    @PostMapping
    public ResponseEntity<Venta> post(@RequestBody VentaDTO input) {
        Venta venta = new Venta();
        venta.setFecha(LocalDate.now());

        Cliente cliente = clienteRepository.findById(input.getIdCliente())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
        venta.setCliente(cliente);

        List<DetalleVenta> detalles = new ArrayList<>();
        double total = 0.0;

        for (DetalleVenta ven : input.getProductos()) {
            Producto producto = productoRepository.findById(ven.getProducto().getId())
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado: " + ven.getProducto().getId()));

            DetalleVenta detalle = new DetalleVenta();
            detalle.setVenta(venta);
            detalle.setProducto(producto);
            detalle.setCantidad(ven.getCantidad());
            detalle.setPrecio(ven.getPrecio() != null ? ven.getPrecio() : producto.getPrecio());
            detalle.setDescripcion(producto.getDescripcion());
            detalle.setId(new DetalleVentaId(null, producto.getId())); // idVenta se completa al guardar

            total += detalle.getCantidad() * detalle.getPrecio();
            detalles.add(detalle);
        }

        venta.setMontoTotal(total);
        venta.setDetalles(detalles);

        ventaRepository.save(venta);

        return ResponseEntity.ok(venta);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Venta> delete(@PathVariable Long id) {
        Optional<Venta> vne = ventaRepository.findById(id);
        if (vne.isPresent()) {
            ventaRepository.delete(vne.get());
            return ResponseEntity.ok(vne.get());
        }else{
            return null;
        }
    }
    
}
