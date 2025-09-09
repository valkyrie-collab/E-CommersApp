package com.valkyrie.cart_service.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "cart")
public class Cart {
    @Id
    private String id;
    private String customerId;
    private String productId;
    private int quantity;

    public String getId() {return id;}

    public Cart setId(String id) {
        this.id = id;
        return this;
    }

    public String getCustomerId() {return customerId;}

    public Cart setCustomerId(String customerId) {
        this.customerId = customerId;
        return this;
    }

    public String getProductId() {return productId;}

    public Cart setProductId(String productId) {
        this.productId = productId;
        return this;
    }

    public int getQuantity() {return quantity;}

    public Cart setQuantity(int quantity) {
        this.quantity = quantity;
        return this;
    }

    @Override
    public String toString() {
        return id + customerId + productId + quantity;
    }
}
