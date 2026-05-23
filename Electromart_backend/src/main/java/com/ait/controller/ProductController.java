package com.ait.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.ait.model.Product;
import com.ait.service.ProductService;
@CrossOrigin(origins = "http://localhost:5174")
@RestController
@RequestMapping("/products")

public class ProductController {

    @Autowired
    private ProductService service;

    @PostMapping
    public Product add(@RequestBody Product p){
    	 System.out.println("DESC: " + p.getDescription()); // 🔥 ADD THIS
        return service.add(p);
    }

  
   /* @GetMapping
    public List<Product> getAll(){
        return service.getAll();
    }*/
    
    
    @GetMapping
    public List<Product> getAll(){
        List<Product> list = service.getAll();

        list.forEach(p -> 
            System.out.println("DB DESC: " + p.getDescription())
        );

        return list;
    }
    
    @PutMapping("/{id}")
    public Product update(@PathVariable Integer id, @RequestBody Product p){
        return service.update(id, p);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id){
        service.delete(id);
    }
    @GetMapping("/category/{category}")
    public List<Product> getByCategory(@PathVariable String category) {
        return service.getProductsByCategory(category);
    }
}