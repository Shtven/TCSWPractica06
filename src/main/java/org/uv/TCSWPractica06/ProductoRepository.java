/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/springframework/Repository.java to edit this template
 */
package org.uv.TCSWPractica06;

import org.springframework.data.repository.CrudRepository;

/**
 *
 * @author gdemg
 */
public interface ProductoRepository extends CrudRepository<Producto, Long> {
    
}
