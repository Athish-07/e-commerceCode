package com.example.ecommerce.dto;

public class OrderCreated {

    private String referenceId;

    public String getReferenceId() {
        return referenceId;
    }

    public OrderCreated(String referenceId) {
        this.referenceId = referenceId;
    }

    public void setReferenceId(String referenceId) {
        this.referenceId = referenceId;
    }
}
