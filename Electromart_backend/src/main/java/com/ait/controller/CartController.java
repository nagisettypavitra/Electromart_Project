package com.ait.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.ait.dto.CartResponse;
import com.ait.service.CartService;

@RestController
@RequestMapping("/cart")
@CrossOrigin
public class CartController {

    @Autowired
    private CartService service;

    @PostMapping("/add/{u}/{p}")
    public void add(@PathVariable Integer u, @PathVariable Integer p){
        service.add(u, p);
    }

    @GetMapping("/{id}")
    public List<CartResponse> get(@PathVariable Integer id){
        return service.get(id);
    }

    @PutMapping("/inc/{id}")
    public void inc(@PathVariable Integer id){
        service.inc(id);
    }

    @PutMapping("/dec/{id}")
    public void dec(@PathVariable Integer id){
        service.dec(id);
    }

    @DeleteMapping("/{id}")
    public void remove(@PathVariable Integer id){
        service.remove(id);
    }
}