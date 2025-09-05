package com.valkyrie.product_service.model;

import jakarta.persistence.*;

import java.util.Date;
import java.util.List;

@Entity
@Table(name = "product")
public class Product {
    @Id
    private String id;
    private String name;
    private String sellerId;
    private String description;
    private Date manufacturingDate;
    private Date expirationDate;
    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL)
    private List<Image> images;

    public String getId() {return id;}

    public Product setId(String id) {
        this.id = id;
        return this;
    }

    public String getName() {return name;}

    public Product setName(String name) {
        this.name = name;
        return this;
    }

    public String getSellerId() {return sellerId;}

    public Product setSellerId(String sellerId) {
        this.sellerId = sellerId;
        return this;
    }

    public String getDescription() {return description;}

    public Product setDescription(String description) {
        this.description = description;
        return this;
    }

    public Date getManufacturingDate() {return manufacturingDate;}

    public Product setManufacturingDate(Date manufacturingDate) {
        this.manufacturingDate = manufacturingDate;
        return this;
    }

    public Date getExpirationDate() {return expirationDate;}

    public Product setExpirationDate(Date expirationDate) {
        this.expirationDate = expirationDate;
        return this;
    }

    public List<Image> getImages() {return images;}

    public Product setImages(List<Image> images) {
        this.images = images;
        return this;
    }

    @Override
    public String toString() {
        return id + name + sellerId + description + expirationDate + manufacturingDate;
    }
}
