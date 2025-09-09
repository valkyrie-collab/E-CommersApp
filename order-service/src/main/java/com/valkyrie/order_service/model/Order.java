package com.valkyrie.order_service.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.Date;

@Entity
@Table(name = "orders")
public class Order {
    @Id
    private String id; //auto
    private String productId; 
    private String customerId; //auto
    private int quantity;
    private Date orderDate;//auto
    private Date cancelDate;

    public String getId() {return id;}

    public Order setId(String id) {
        this.id = id;
        return this;
    }

    public String getProductId() {
        return productId;
    }

    public Order setProductId(String productId) {
        this.productId = productId;
        return this;
    }

    public String getCustomerId() {
        return customerId;
    }

    public Order setCustomerId(String customerId) {
        this.customerId = customerId;
        return this;
    }

    public int getQuantity() {
        return quantity;
    }

    public Order setQuantity(int quantity) {
        this.quantity = quantity;
        return this;
    }

    public Date getOrderDate() {
        return orderDate;
    }

    public Order setOrderDate(Date orderDate) {
        this.orderDate = orderDate;
        return this;
    }

    public Date getCancelDate() {
        return cancelDate;
    }

    public Order setCancelDate(Date cancelDate) {
        this.cancelDate = cancelDate;
        return this;
    }
    
    @Override
    public String toString() {
        return id + productId + customerId + quantity + orderDate + cancelDate;
    }
}
