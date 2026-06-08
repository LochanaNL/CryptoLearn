package com.cryptolearn.service;

import com.cryptolearn.dto.PortfolioSummaryDTO;
import com.cryptolearn.entity.Portfolio;
import com.cryptolearn.entity.PortfolioHolding;
import com.cryptolearn.repository.PortfolioRepository;
import com.cryptolearn.repository.PortfolioHoldingRepository;
import com.cryptolearn.service.CoinPriceService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PortfolioService {

    private final PortfolioRepository portfolioRepository;
    private final PortfolioHoldingRepository portfolioHoldingRepository;
    private final CoinPriceService coinPriceService;

    public PortfolioService(
            PortfolioRepository portfolioRepository,
            PortfolioHoldingRepository portfolioHoldingRepository,
            CoinPriceService coinPriceService) {

        this.portfolioRepository = portfolioRepository;
        this.portfolioHoldingRepository = portfolioHoldingRepository;
        this.coinPriceService = coinPriceService;
    }   

    public Portfolio getPortfolio(Long userId) {
        return portfolioRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Portfolio not found for userId: " + userId));
    }

    public Portfolio savePortfolio(Portfolio portfolio) {
        return portfolioRepository.save(portfolio);
    }

    public PortfolioSummaryDTO getPortfolioSummary(Long userId) {

    Portfolio portfolio = portfolioRepository.findById(userId)
            .orElseThrow(() ->
                    new RuntimeException(
                            "Portfolio not found for userId: " + userId));

    List<PortfolioHolding> holdings =
            portfolioHoldingRepository.findByUserId(userId);

    double totalInvested = 0;
    double currentPortfolioValue = 0;

    for (PortfolioHolding holding : holdings) {

        totalInvested += holding.getAmountInvested();

        Double currentPrice =
                coinPriceService.getPrice(
                        holding.getCoinSymbol());

        currentPortfolioValue +=
                holding.getQuantity() * currentPrice;
    }

    double profitLoss =
            currentPortfolioValue - totalInvested;

    PortfolioSummaryDTO summary =
            new PortfolioSummaryDTO();

    summary.setUserId(userId);
    summary.setCurrentBalance(
            portfolio.getCurrentBalance());

    summary.setTotalInvested(totalInvested);

    summary.setNumberOfHoldings(
            holdings.size());

    summary.setCurrentPortfolioValue(
            currentPortfolioValue);

    summary.setProfitLoss(profitLoss);

    return summary;
}
}