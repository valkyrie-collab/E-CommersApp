package com.valkyrie.order_service.repository;

import com.valkyrie.order_service.model.Order;

import feign.Param;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface OrderRepo extends JpaRepository<Order, String> {

    List<Order> findAllByCustomerId(String customerId);

    @Transactional
    @Modifying
    @Query("update Order o set o.cancelDate = :cancel where o.id = :orderId")
    void cancelOrder(@Param("orderId") String orderId, @Param("cancel") Date cancel);
}
