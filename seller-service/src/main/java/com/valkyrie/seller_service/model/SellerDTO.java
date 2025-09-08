package com.valkyrie.seller_service.model;

import java.util.List;

public class SellerDTO {
    private String username;
    private String email;
    private String firstName;
    private String secondName;
    private Long number;
    private String address;
    private ImageDTO image;
    private DocumentDTO document;
    private List<ProductDTO> productDTOs;

    public String getUsername() {
        return username;
    }

    public SellerDTO setUsername(String username) {
        this.username = username;
        return this;
    }

    public String getEmail() {
        return email;
    }

    public SellerDTO setEmail(String email) {
        this.email = email;
        return this;
    }

    public String getFirstName() {
        return firstName;
    }

    public SellerDTO setFirstName(String firstName) {
        this.firstName = firstName;
        return this;
    }

    public String getSecondName() {
        return secondName;
    }

    public SellerDTO setSecondName(String secondName) {
        this.secondName = secondName;
        return this;
    }

    public Long getNumber() {
        return number;
    }

    public SellerDTO setNumber(Long number) {
        this.number = number;
        return this;
    }

    public String getAddress() {
        return address;
    }

    public SellerDTO setAddress(String address) {
        this.address = address;
        return this;
    }

    public ImageDTO getImage() {
        return image;
    }

    public SellerDTO setImage(ImageDTO image) {
        this.image = image;
        return this;
    }

    public DocumentDTO getDocument() {
        return document;
    }

    public SellerDTO setDocument(DocumentDTO document) {
        this.document = document;
        return this;
    }

    public List<ProductDTO> getProductDTOs() {return productDTOs;}

    public SellerDTO setProductDTOs(List<ProductDTO> productDTOs) {
        this.productDTOs = productDTOs;
        return this;
    }
}
