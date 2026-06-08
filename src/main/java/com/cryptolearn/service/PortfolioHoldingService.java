package com.cryptolearn.service;

import com.cryptolearn.dto.PortfolioHoldingRequestDTO;
import com.cryptolearn.entity.PortfolioHolding;
import com.cryptolearn.repository.PortfolioHoldingRepository;

import com.cryptolearn.dto.HoldingSummaryDTO;
import com.cryptolearn.repository.PortfolioHoldingRepository;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PortfolioHoldingService {

    private final PortfolioHoldingRepository portfolioHoldingRepository;
    private final CoinPriceService coinPriceService;
    public PortfolioHoldingService(
        PortfolioHoldingRepository portfolioHoldingRepository,
        CoinPriceService coinPriceService) {

    this.portfolioHoldingRepository =
            portfolioHoldingRepository;

    this.coinPriceService =
            coinPriceService;
    }

    public PortfolioHolding addHolding(
            PortfolioHoldingRequestDTO request) {

        PortfolioHolding holding = new PortfolioHolding();

        holding.setUserId(request.getUserId());
        holding.setCoinSymbol(request.getCoinSymbol());
        holding.setQuantity(request.getQuantity());
       holding.setAmountInvested(request.getAmountInvested());

        return portfolioHoldingRepository.save(holding);
    }

    public List<PortfolioHolding> getUserHoldings(
            Long userId) {

        return portfolioHoldingRepository.findByUserId(userId);
    }

    public List<HoldingSummaryDTO>
getHoldingSummary(Long userId) {

    List<PortfolioHolding> holdings =
            portfolioHoldingRepository
                    .findByUserId(userId);

    List<HoldingSummaryDTO> summaryList =
            new ArrayList<>();

    for (PortfolioHolding holding : holdings) {

        Double currentPrice =
        coinPriceService.getPrice(
                holding.getCoinSymbol()
                       .trim()
                       .toUpperCase()
        );
        System.out.println(
    "Coin = "
    + holding.getCoinSymbol()
    + " Price = "
    + currentPrice
);
        Double currentValue =
                holding.getQuantity()
                * currentPrice;

        Double profitLoss =
                currentValue
                - holding.getAmountInvested();

        HoldingSummaryDTO dto =
                new HoldingSummaryDTO();

        dto.setCoinSymbol(
                holding.getCoinSymbol());

        dto.setQuantity(
                holding.getQuantity());

        dto.setAmountInvested(
                holding.getAmountInvested());

        dto.setCurrentPrice(
                currentPrice);

        dto.setCurrentValue(
                currentValue);

        dto.setProfitLoss(
                profitLoss);

        summaryList.add(dto);
    }

    return summaryList;
}
}