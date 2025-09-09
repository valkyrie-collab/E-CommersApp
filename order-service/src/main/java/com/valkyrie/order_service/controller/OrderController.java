package com.valkyrie.order_service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.valkyrie.order_service.model.Order;
import com.valkyrie.order_service.model.OrderDTO;
import com.valkyrie.order_service.service.OrderService;

@RestController
@RequestMapping("/order")
public class OrderController {
    private OrderService service;
    @Autowired
    private void setService(OrderService service) {this.service = service;}

    @PostMapping("/save-order")
    public ResponseEntity<String> save(
        @RequestParam String token, @RequestBody Order order) {return service.save(token, order);}

    @GetMapping("/find-order")
    public ResponseEntity<List<OrderDTO>> find(@RequestParam String token) {return service.find(token);}

    @PostMapping("/cancel-order")
    public ResponseEntity<String> cancel(@RequestParam String orderId) {return service.cancel(orderId);}

    @DeleteMapping("/delete-order")
    public ResponseEntity<String> delete(@RequestParam String orderId) {return service.delete(orderId);}
}
