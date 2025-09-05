package com.valkyrie.product_service.model;

import java.util.Date;
import java.util.List;

public class ProductDTO {
    private String id;
    private String name;
    private String sellerId;
    private String description;
    private Date manufacturingDate;
    private Date expirationDate;
    private List<ImageDTO> images;

    public String getId() {
        return id;
    }

    public ProductDTO setId(String id) {
        this.id = id;
        return this;
    }

    public String getName() {
        return name;
    }

    public ProductDTO setName(String name) {
        this.name = name;
        return this;
    }

    public String getSellerId() {
        return sellerId;
    }

    public ProductDTO setSellerId(String sellerId) {
        this.sellerId = sellerId;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public ProductDTO setDescription(String description) {
        this.description = description;
        return this;
    }

    public Date getManufacturingDate() {
        return manufacturingDate;
    }

    public ProductDTO setManufacturingDate(Date manufacturingDate) {
        this.manufacturingDate = manufacturingDate;
        return this;
    }

    public Date getExpirationDate() {
        return expirationDate;
    }

    public ProductDTO setExpirationDate(Date expirationDate) {
        this.expirationDate = expirationDate;
        return this;
    }

    public List<ImageDTO> getImages() {
        return images;
    }

    public ProductDTO setImages(List<ImageDTO> images) {
        this.images = images;
        return this;
    }
}
