package com.cryptolearn.dto;

public class BuyCoinRequestDTO {

    private Long userId;
    private String coinSymbol;
    private Double quantity;
    private Double pricePerCoin;

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getCoinSymbol() {
        return coinSymbol;
    }

    public void setCoinSymbol(String coinSymbol) {
        this.coinSymbol = coinSymbol;
    }

    public Double getQuantity() {
        return quantity;
    }

    public void setQuantity(Double quantity) {
        this.quantity = quantity;
    }

    public Double getPricePerCoin() {
        return pricePerCoin;
    }

    public void setPricePerCoin(Double pricePerCoin) {
        this.pricePerCoin = pricePerCoin;
    }
}