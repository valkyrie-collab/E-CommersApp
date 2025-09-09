package com.valkyrie.order_service.service;

import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.valkyrie.order_service.config.TokenConfig;
import com.valkyrie.order_service.feign.ProductFeignController;
import com.valkyrie.order_service.model.Order;
import com.valkyrie.order_service.model.OrderDTO;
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

    public ResponseEntity<String> save(String token, Order order) {
        repo.save(
            order.setId(UUID.randomUUID().toString())
            .setCustomerId(config.getUsername(token))
            .setOrderDate(new Date(System.currentTimeMillis()))
        );

        return ResponseEntity.status(HttpStatus.ACCEPTED).body("saved successfully...");
    }

    public ResponseEntity<List<OrderDTO>> find(String token) {
        String username = config.getUsername(token);
        List<Order> orders = repo.findAllByCustomerId(username);
        List<OrderDTO> orderDTOs = new LinkedList<>();

        if (orders.isEmpty()) {return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);}

        for (Order order : orders) {
            orderDTOs.add(
                new OrderDTO().setCustomerId(username).setQuantity(order.getQuantity())
                .setId(order.getId()).setOrderDate(order.getOrderDate())
                .setCancelDate(order.getCancelDate()).setProductId(order.getProductId())
            );
        }

        return ResponseEntity.status(HttpStatus.OK).body(orderDTOs);
    } 
}
