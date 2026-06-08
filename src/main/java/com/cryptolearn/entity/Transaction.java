package com.cryptolearn.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "transaction_id")
    private Long transactionId;

    @Column(name = "user_id")
    private Long userId;

    @Column(name = "coin_symbol")
    private String coinSymbol;

    @Enumerated(EnumType.STRING)
    @Column(name = "transaction_type")
    private TransactionType transactionType;

    private Double quantity;

    @Column(name = "price_per_coin")
    private Double pricePerCoin;

    @Column(name = "total_amount")
    private Double totalAmount;

    @Column(name = "transaction_time")
    private LocalDateTime transactionTime;

    // Generate getters and 
    public Long getTransactionId() {
    return transactionId;
}

public void setTransactionId(Long transactionId) {
    this.transactionId = transactionId;
}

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

public TransactionType getTransactionType() {
    return transactionType;
}

public void setTransactionType(TransactionType transactionType) {
    this.transactionType = transactionType;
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

public Double getTotalAmount() {
    return totalAmount;
}

public void setTotalAmount(Double totalAmount) {
    this.totalAmount = totalAmount;
}

public LocalDateTime getTransactionTime() {
    return transactionTime;
}

public void setTransactionTime(LocalDateTime transactionTime) {
    this.transactionTime = transactionTime;
}
}