package com.valkyrie.cart_service.service;

import java.util.Base64;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.valkyrie.cart_service.config.TokenConfig;
import com.valkyrie.cart_service.feign.ProductFeignController;
import com.valkyrie.cart_service.model.Cart;
import com.valkyrie.cart_service.model.CartDTO;
import com.valkyrie.cart_service.model.ProductDTO;
import com.valkyrie.cart_service.repository.CartRepository;

@Service
public class CartService {
    private CartRepository repo;
    @Autowired
    private void setRepo(CartRepository repo) {this.repo = repo;}

    private TokenConfig config;
    @Autowired
    private void setConfig(TokenConfig config) {this.config = config;}

    private ProductFeignController feign;
    @Autowired
    private void setFeign(ProductFeignController feign) {this.feign = feign;}

    @Transactional
    public ResponseEntity<String> save(String token, String quantity, String productId) {
        repo.save(
            new Cart().setCustomerId(config.getUsername(token))
                .setId(UUID.randomUUID().toString())
                .setQuantity(Integer.parseInt(new String(Base64.getDecoder().decode(quantity))))
                .setProductId(new String(Base64.getDecoder().decode(productId)))
        );

        return ResponseEntity.status(HttpStatus.ACCEPTED).body("saved into the cart.....");
    }

    @Transactional
    public ResponseEntity<List<CartDTO>> find(String token) {
        String username = config.getUsername(token);
        List<Cart> carts = repo.findAllByCustomerId(username);
        List<CartDTO> cartDTOs = new LinkedList<>();

        if (carts.isEmpty()) {return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);}

        for (Cart cart : carts) {
            ResponseEntity<ProductDTO> response = feign.findById(
                Base64.getEncoder().encodeToString(cart.getProductId().getBytes())
            );

            if (!response.getStatusCode().equals(HttpStatusCode.valueOf(200))) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
            }

            cartDTOs.add(
                new CartDTO().setCustomerId(username)
                    .setId(cart.getId()).setQuantity(cart.getQuantity())
                    .setProductDTO(response.getBody())
            );
        }

        return ResponseEntity.status(HttpStatus.OK).body(cartDTOs);
    }

    @Transactional
    public ResponseEntity<String> remove(String cartId) {
        cartId = new String(Base64.getDecoder().decode(cartId));
        Cart cart = repo.findById(cartId).orElse(null);

        if (cart == null) {return ResponseEntity.status(HttpStatus.OK).body("Already has been remove...");}

        repo.deleteById(cartId);

        return ResponseEntity.status(HttpStatus.OK).body("deleted successfully.....");
    }
}
