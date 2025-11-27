/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/springframework/RestController.java to edit this template
 */
package org.uv.TCSWPractica06;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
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
@RequestMapping("/cliente")
public class ClienteController {
    
    @Autowired
    private ClienteRepository clienteRepository;
    
    @GetMapping()
    public List<Cliente> list() {
        return (List<Cliente>) clienteRepository.findAll();
    }
    
    @GetMapping("/{id}")
    public Object get(@PathVariable Long id) {
        Optional<Cliente> c = clienteRepository.findById(id);
        if (!c.isEmpty()) {
            return c.get();
        } else {
            return null;
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Cliente> put(@PathVariable Long id, @RequestBody Cliente input) {
        Optional<Cliente> cliente= clienteRepository.findById(id);
        if(!cliente.isEmpty()) {
            cliente.get().setNombre(input.getNombre());
            cliente.get().setDireccion(input.getDireccion());
            cliente.get().setTelefono(input.getTelefono());
            clienteRepository.save(cliente.get());
            return ResponseEntity.ok(cliente.get());
        }else{
            return null;
        }
    }
    
    @PostMapping
    public ResponseEntity<Cliente> post(@RequestBody Cliente input) {
        Cliente newCliente= clienteRepository.save(input);
        return ResponseEntity.ok(newCliente);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Cliente> delete(@PathVariable Long id) {
        Optional<Cliente> cliente=clienteRepository.findById(id);
        if(!cliente.isEmpty()){
            clienteRepository.delete(cliente.get());
            return ResponseEntity.ok().body(cliente.get());
        }else{
            return null;
        }
    }
    
}
