/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/springframework/RestController.java to edit this template
 */
package org.uv.TCSWPractica06;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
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
@RequestMapping("/productos")
public class ProductosController {

    @Autowired
    private ProductoRepository productoRepository;

    @GetMapping()
    public List<Producto> list() {

        return (List<Producto>) productoRepository.findAll();
    }
    
    @GetMapping("/{id}")
    public Producto get(@PathVariable Long id) {
        Optional<Producto> p = productoRepository.findById(id);
        if (!p.isEmpty()) {
            return p.get();
        } else {
            return null;
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Producto> put(@PathVariable Long id, @RequestBody Producto input) {
        Optional<Producto> p = productoRepository.findById(id);
        if(!p.isEmpty()) {
            p.get().setDescripcion(input.getDescripcion());
            p.get().setPrecio(input.getPrecio());
            productoRepository.save(p.get());
            return ResponseEntity.ok(p.get());
        }else {
            return null;
        }
    }
    
    @PostMapping
    public ResponseEntity<Producto> post(@RequestBody Producto input) {
        Producto newProducto= productoRepository.save(input);
        return ResponseEntity.ok(newProducto);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Producto> delete(@PathVariable long id) {
        Optional<Producto> p = productoRepository.findById(id);
        if(!p.isEmpty()) {
            productoRepository.deleteById(id);
            return ResponseEntity.ok(p.get());
        }else {
            return null;
        }
    }
    
}
