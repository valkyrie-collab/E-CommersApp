package com.valkyrie.order_service.model;

import java.util.Date;
import java.util.List;

public class OrderDTO {
    private String id;
    // private String productId;
    private String customerId;
    private int quantity;
    private Date orderDate;
    private Date cancelDate;
    private List<ProductDTO> products;

    public List<ProductDTO> getProducts() {
        return products;
    }

    public OrderDTO setProducts(List<ProductDTO> products) {
        this.products = products;
        return this;
    }

    public String getId() {return id;}

    public OrderDTO setId(String id) {
        this.id = id;
        return this;
    }

    // public String getProductId() {
    //     return productId;
    // }

    // public OrderDTO setProductId(String productId) {
    //     this.productId = productId;
    //     return this;
    // }

    public String getCustomerId() {
        return customerId;
    }

    public OrderDTO setCustomerId(String customerId) {
        this.customerId = customerId;
        return this;
    }

    public int getQuantity() {
        return quantity;
    }

    public OrderDTO setQuantity(int quantity) {
        this.quantity = quantity;
        return this;
    }

    public Date getOrderDate() {
        return orderDate;
    }

    public OrderDTO setOrderDate(Date orderDate) {
        this.orderDate = orderDate;
        return this;
    }

    public Date getCancelDate() {
        return cancelDate;
    }

    public OrderDTO setCancelDate(Date cancelDate) {
        this.cancelDate = cancelDate;
        return this;
    }
}
