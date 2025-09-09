package com.valkyrie.cart_service.model;
public class CartDTO {
    private String id;
    private String customerId;
    private int quantity;
    private ProductDTO productDTO;

    public String getId() {return id;}

    public CartDTO setId(String id) {
        this.id = id;
        return this;
    }

    public String getCustomerId() {return customerId;}

    public CartDTO setCustomerId(String customerId) {
        this.customerId = customerId;
        return this;
    }

    public ProductDTO getProductDTO() {return productDTO;}

    public CartDTO setProductDTO(ProductDTO productDTO) {
        this.productDTO = productDTO;
        return this;
    }

    public int getQuantity() {return quantity;}

    public CartDTO setQuantity(int quantity) {
        this.quantity = quantity;
        return this;
    }
}
