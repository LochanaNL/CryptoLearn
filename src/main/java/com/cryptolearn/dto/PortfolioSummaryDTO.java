package com.cryptolearn.dto;

public class PortfolioSummaryDTO {

    private Long userId;
    private Double currentBalance;
    private Double totalInvested;
    private int numberOfHoldings;
    private Double currentPortfolioValue;
    private Double profitLoss;

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Double getCurrentBalance() {
        return currentBalance;
    }

    public void setCurrentBalance(Double currentBalance) {
        this.currentBalance = currentBalance;
    }

    public Double getTotalInvested() {
        return totalInvested;
    }

    public void setTotalInvested(Double totalInvested) {
        this.totalInvested = totalInvested;
    }

    public int getNumberOfHoldings() {
        return numberOfHoldings;
    }

    public void setNumberOfHoldings(int numberOfHoldings) {
        this.numberOfHoldings = numberOfHoldings;
    }

    public Double getCurrentPortfolioValue() {
        return currentPortfolioValue;
    }

    public void setCurrentPortfolioValue(Double currentPortfolioValue) {
        this.currentPortfolioValue = currentPortfolioValue;
    }

    public Double getProfitLoss() {
        return profitLoss;
    }

    public void setProfitLoss(Double profitLoss) {
        this.profitLoss = profitLoss;
    }
}