/*package com.ait.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;

import com.ait.model.*;
import com.ait.dto.CartResponse;
import com.ait.repository.*;

@Service
public class CartService {

    @Autowired
    private CartRepository repo;

    @Autowired
    private ProductRepository productRepo;

    public void add(Integer userId, Integer productId){

        Cart c = repo.findByUserIdAndProductId(userId, productId);

        if(c != null){
            c.setQuantity(c.getQuantity() + 1);
        } else {
            c = new Cart();
            c.setUserId(userId);
            c.setProductId(productId);
            c.setQuantity(1);
        }

        repo.save(c);
    }

    public List<CartResponse> get(Integer userId){

        List<Cart> carts = repo.findByUserId(userId);
        List<CartResponse> list = new ArrayList<>();

        for(Cart c : carts){

            Product p = productRepo.findById(c.getProductId()).get();

            CartResponse res = new CartResponse();
            res.setCartId(c.getId());
            res.setProductId(p.getId());
            res.setProductName(p.getName());
            res.setPrice(p.getPrice());
            res.setQuantity(c.getQuantity());

            list.add(res);
        }

        return list;
    }

    public void inc(Integer id){
        Cart c = repo.findById(id).get();
        c.setQuantity(c.getQuantity() + 1);
        repo.save(c);
    }

    public void dec(Integer id){

        Cart c = repo.findById(id).get();

        if(c.getQuantity() > 1){
            c.setQuantity(c.getQuantity() - 1);
            repo.save(c);
        } else {
            repo.delete(c);
        }
    }

    public void remove(Integer id){
        repo.deleteById(id);
    }
}   */

package com.ait.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;

import com.ait.model.*;
import com.ait.dto.CartResponse;
import com.ait.repository.*;

@Service
public class CartService {

    @Autowired
    private CartRepository repo;

    @Autowired
    private ProductRepository productRepo;

    // ✅ ADD TO CART
    public void add(Integer userId, Integer productId){

        Cart c = repo.findByUserIdAndProductId(userId, productId);

        if(c != null){
            c.setQuantity(c.getQuantity() + 1);
        } else {
            c = new Cart();
            c.setUserId(userId);
            c.setProductId(productId);
            c.setQuantity(1);
        }

        repo.save(c);
    }

    // ✅ GET CART (UPDATED WITH IMAGE)
    public List<CartResponse> get(Integer userId){

        List<Cart> carts = repo.findByUserId(userId);
        List<CartResponse> list = new ArrayList<>();

        for(Cart c : carts){

            Product p = productRepo.findById(c.getProductId()).get();

            CartResponse res = new CartResponse();
            res.setCartId(c.getId());
            res.setProductId(p.getId());
            res.setProductName(p.getName());
            res.setPrice(p.getPrice());
            res.setQuantity(c.getQuantity());

            // 🔥 NEW LINE (VERY IMPORTANT)
            res.setImage(p.getImage());

            list.add(res);
        }

        return list;
    }

    // ✅ INCREASE QUANTITY
    public void inc(Integer id){
        Cart c = repo.findById(id).get();
        c.setQuantity(c.getQuantity() + 1);
        repo.save(c);
    }

    // ✅ DECREASE QUANTITY
    public void dec(Integer id){

        Cart c = repo.findById(id).get();

        if(c.getQuantity() > 1){
            c.setQuantity(c.getQuantity() - 1);
            repo.save(c);
        } else {
            repo.delete(c);
        }
    }

    // ✅ REMOVE ITEM
    public void remove(Integer id){
        repo.deleteById(id);
    }
}