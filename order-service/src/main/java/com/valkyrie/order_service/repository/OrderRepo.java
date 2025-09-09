package com.valkyrie.order_service.repository;

import com.valkyrie.order_service.model.Order;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepo extends JpaRepository<Order, String> {
    List<Order> findAllByCustomerId(String customerId);
}
