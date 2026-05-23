package com.ait.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import com.ait.model.Product;
import com.ait.repository.ProductRepository;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repo;

    public Product add(Product p){
        return repo.save(p);
    }

    public List<Product> getAll(){
        return repo.findAll();
    }
    
    /*public Product update(Integer id, Product p){

        Product existing = repo.findById(id).get();

        existing.setName(p.getName());
        existing.setPrice(p.getPrice());
        existing.setDescription(p.getDescription());
        existing.setImage(p.getImage());

        return repo.save(existing);
    }*/
    
    public Product update(Integer id, Product p){

        Product existing = repo.findById(id).orElseThrow();

        existing.setName(p.getName());
        existing.setPrice(p.getPrice());
        existing.setDescription(p.getDescription());
        existing.setImage(p.getImage());
        existing.setCategory(p.getCategory()); // 🔥 MISSING FIX

        return repo.save(existing);
    }

    public void delete(Integer id){
        repo.deleteById(id);
    }
    // get by category 🔥
    public List<Product> getProductsByCategory(String category) {
        return repo.findByCategory(category);
    }
}