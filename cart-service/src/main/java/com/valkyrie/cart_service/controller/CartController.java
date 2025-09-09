package com.valkyrie.cart_service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.valkyrie.cart_service.model.CartDTO;
import com.valkyrie.cart_service.service.CartService;

@RestController
@RequestMapping("/cart")
public class CartController {
    private CartService service;
    @Autowired
    private void setService(CartService service) {this.service = service;}

    @PostMapping("/save-cart")
    public ResponseEntity<String> save(
        @RequestParam String token, @RequestParam String quantity, @RequestParam String productId) {
            return service.save(token, quantity, productId);
    }

    @GetMapping("/find-carts")
    public ResponseEntity<List<CartDTO>> find(@RequestParam String token) {return service.find(token);}

    @DeleteMapping("/remove-cart")
    public ResponseEntity<String> remove(@RequestParam String cartId) {return service.remove(cartId);}
}
