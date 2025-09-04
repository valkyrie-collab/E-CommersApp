package com.valkyrie.seller_service.model;

import jakarta.persistence.*;

@Entity
@Table(name = "seller")
public class Seller {
    @Id
    private String username;
    private String email;
    private String firstName;
    private String secondName;
    private Long number;
    private String address;
    @OneToOne(mappedBy = "seller", cascade = CascadeType.ALL)
    private Image image;
    @OneToOne(mappedBy = "seller", cascade = CascadeType.ALL)
    private Document document;

    public String getUsername() {
        return username;
    }

    public Seller setUsername(String username) {
        this.username = username;
        return this;
    }

    public String getEmail() {
        return email;
    }

    public Seller setEmail(String email) {
        this.email = email;
        return this;
    }

    public String getFirstName() {
        return firstName;
    }

    public Seller setFirstName(String firstName) {
        this.firstName = firstName;
        return this;
    }

    public String getSecondName() {
        return secondName;
    }

    public Seller setSecondName(String secondName) {
        this.secondName = secondName;
        return this;
    }

    public Long getNumber() {
        return number;
    }

    public Seller setNumber(Long number) {
        this.number = number;
        return this;
    }

    public String getAddress() {
        return address;
    }

    public Seller setAddress(String address) {
        this.address = address;
        return this;
    }

    public Image getImage() {
        return image;
    }

    public Seller setImage(Image image) {
        this.image = image;
        return this;
    }

    public Document getDocument() {
        return document;
    }

    public Seller setDocument(Document document) {
        this.document = document;
        return this;
    }

    @Override
    public String toString() {
        return username + email + firstName + secondName + address + number;
    }
}
