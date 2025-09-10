package com.valkyrie.order_service.service;

import java.util.Base64;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.valkyrie.order_service.config.TokenConfig;
import com.valkyrie.order_service.feign.ProductFeignController;
import com.valkyrie.order_service.model.Order;
import com.valkyrie.order_service.model.OrderDTO;
import com.valkyrie.order_service.model.ProductDTO;
import com.valkyrie.order_service.repository.OrderRepo;

@Service
public class OrderService {
    private OrderRepo repo;
    @Autowired
    private void setRepo(OrderRepo repo) {this.repo = repo;}

    private TokenConfig config;
    @Autowired
    private void setConfig(TokenConfig config) {this.config = config;}

    private ProductFeignController feign;
    @Autowired
    private void setFeign(ProductFeignController feign) {this.feign = feign;}

    @Transactional
    public ResponseEntity<String> save(String token, Order order) {
        repo.save(
            order.setId(UUID.randomUUID().toString())
            .setCustomerId(config.getUsername(token))
            .setOrderDate(new Date(System.currentTimeMillis()))
        );

        return ResponseEntity.status(HttpStatus.ACCEPTED).body("saved successfully...");
    }

    @Transactional
    public ResponseEntity<List<OrderDTO>> find(String token) {
        String username = config.getUsername(token);
        List<Order> orders = repo.findAllByCustomerId(username);
        List<OrderDTO> orderDTOs = new LinkedList<>();
        ProductDTO productDTO = null;

        if (orders.isEmpty()) {return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);}

        for (Order order : orders) {
            ResponseEntity<ProductDTO> response = feign.findById(
                Base64.getEncoder().encodeToString(order.getProductId().getBytes())
            );

            if (!response.getStatusCode().equals(HttpStatusCode.valueOf(200))) {
                productDTO = new ProductDTO();
            } else {productDTO = response.getBody();}

            orderDTOs.add(
                new OrderDTO().setCustomerId(username).setQuantity(order.getQuantity())
                .setId(order.getId()).setOrderDate(order.getOrderDate())
                .setCancelDate(order.getCancelDate()).setProduct(productDTO)
            );
        }

        return ResponseEntity.status(HttpStatus.OK).body(orderDTOs);
    } 

    @Transactional
    public ResponseEntity<String> cancel(String orderId) {
        orderId = new String(Base64.getDecoder().decode(orderId));
        Order order = repo.findById(orderId).orElse(null);

        if (order == null) {return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("There is no such order");}

        repo.cancelOrder(orderId, new Date(System.currentTimeMillis()));

        return ResponseEntity.status(HttpStatus.ACCEPTED).body("Order canceled....");
    }

    @Transactional
    public ResponseEntity<String> delete(String orderId) {
        orderId = new String(Base64.getDecoder().decode(orderId));
        Order order = repo.findById(orderId).orElse(null);

        if (order == null) {return ResponseEntity.status(HttpStatus.OK).body("Already deleted....");}

        repo.deleteById(orderId);

        return repo.findById(orderId).orElse(null) == null?
            ResponseEntity.status(HttpStatus.OK).body("Deletion successful....") : 
            ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Not Deleted....");
    }
}
