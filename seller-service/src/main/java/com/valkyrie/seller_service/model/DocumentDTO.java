package com.valkyrie.seller_service.model;

import java.util.Base64;

public class DocumentDTO {
    private int id;
    private String name;
    private String type;
    private byte[] data;

    public String getName() {return name;}

    public DocumentDTO setName(String name) {
        this.name = name;
        return this;
    }

    public String getType() {return type;}

    public DocumentDTO setType(String type) {
        this.type = type;
        return this;
    }

    public int getId() {return id;}

    public DocumentDTO setId(int id) {
        this.id = id;
        return this;
    }

    public byte[] getData() {return data;}

    public DocumentDTO setData(byte[] data) {
        this.data = Base64.getEncoder().encode(data);
        return this;
    }
}
