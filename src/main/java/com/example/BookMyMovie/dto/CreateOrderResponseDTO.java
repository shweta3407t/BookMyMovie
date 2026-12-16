package com.example.BookMyMovie.dto;

public class CreateOrderResponseDTO {

    private String orderId;
    private Integer amountInPaise;
    private String currency;
    private String keyId;

    public CreateOrderResponseDTO(String orderId, Integer amountInPaise, String currency, String keyId) {
        this.orderId = orderId;
        this.amountInPaise = amountInPaise;
        this.currency = currency;
        this.keyId = keyId;
    }

    public String getOrderId() {
        return orderId;
    }

    public Integer getAmountInPaise() {
        return amountInPaise;
    }

    public String getCurrency() {
        return currency;
    }

    public String getKeyId() {
        return keyId;
    }
}
