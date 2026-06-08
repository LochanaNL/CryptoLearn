package com.cryptolearn.service;

import com.cryptolearn.dto.BuyCoinRequestDTO;
import com.cryptolearn.dto.SellCoinRequestDTO;
import com.cryptolearn.entity.*;
import com.cryptolearn.repository.*;
import com.cryptolearn.service.CoinPriceService;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class TradeService {

    private final PortfolioRepository portfolioRepository;
    private final PortfolioHoldingRepository holdingRepository;
    private final TransactionRepository transactionRepository;
    private final CoinPriceService coinPriceService;

    public TradeService(
            PortfolioRepository portfolioRepository,
            PortfolioHoldingRepository holdingRepository,
            TransactionRepository transactionRepository,
            CoinPriceService coinPriceService) {

        this.portfolioRepository = portfolioRepository;
        this.holdingRepository = holdingRepository;
        this.transactionRepository = transactionRepository;
        this.coinPriceService = coinPriceService;
    }

    public String buyCoin(BuyCoinRequestDTO request) {

        Portfolio portfolio =
                portfolioRepository.findById(
                        request.getUserId()
                ).orElseThrow();

        double totalCost =
                request.getQuantity()
                * request.getPricePerCoin();

        if (portfolio.getCurrentBalance() < totalCost) {
            throw new RuntimeException(
                    "Insufficient balance"
            );
        }

        portfolio.setCurrentBalance(
                portfolio.getCurrentBalance()
                - totalCost
        );

        portfolioRepository.save(portfolio);

        PortfolioHolding holding =
                holdingRepository.findByUserIdAndCoinSymbol(
                        request.getUserId(),
                        request.getCoinSymbol()
                );

        if (holding == null) {

            holding = new PortfolioHolding();

            holding.setUserId(
                    request.getUserId()
            );

            holding.setCoinSymbol(
                    request.getCoinSymbol()
            );

            holding.setQuantity(
                    request.getQuantity()
            );

            holding.setAmountInvested(
                    totalCost
            );

        } else {

            holding.setQuantity(
                    holding.getQuantity()
                    + request.getQuantity()
            );

            holding.setAmountInvested(
                    holding.getAmountInvested()
                    + totalCost
            );
        }

        holdingRepository.save(holding);

        Transaction transaction =
                new Transaction();

        transaction.setUserId(
                request.getUserId()
        );

        transaction.setCoinSymbol(
                request.getCoinSymbol()
        );

        transaction.setTransactionType(
                TransactionType.BUY
        );

        transaction.setQuantity(
                request.getQuantity()
        );

        transaction.setPricePerCoin(
                request.getPricePerCoin()
        );

        transaction.setTotalAmount(
                totalCost
        );

        transaction.setTransactionTime(
                LocalDateTime.now()
        );

        transactionRepository.save(transaction);

        return "Coin purchased successfully";


    }
public String sellCoin(SellCoinRequestDTO request) {
        Double currentPrice =
        coinPriceService.getPrice(
                request.getCoinSymbol()
        );
    PortfolioHolding holding =
            holdingRepository.findByUserIdAndCoinSymbol(
                    request.getUserId(),
                    request.getCoinSymbol()
            );

    if (holding == null) {
        throw new RuntimeException(
                "Coin not found in holdings"
        );
    }

    if (holding.getQuantity() <
            request.getQuantity()) {

        throw new RuntimeException(
                "Insufficient coin quantity"
        );
    }

    double saleAmount =
        request.getQuantity()
        * currentPrice;

    Portfolio portfolio =
            portfolioRepository.findById(
                    request.getUserId()
            ).orElseThrow();

    portfolio.setCurrentBalance(
            portfolio.getCurrentBalance()
            + saleAmount
    );

    portfolioRepository.save(portfolio);

    
    if (holding.getQuantity() <= 0) {
        holdingRepository.delete(holding);
        } else {
        holdingRepository.save(holding);
        }

double oldQuantity = holding.getQuantity();

double investedReduction =
        holding.getAmountInvested()
        * (request.getQuantity() / oldQuantity);
        
holding.setQuantity(
        oldQuantity - request.getQuantity()
);

holding.setAmountInvested(
        holding.getAmountInvested()
        - investedReduction
);


    Transaction transaction =
            new Transaction();

    transaction.setUserId(
            request.getUserId()
    );

    transaction.setCoinSymbol(
            request.getCoinSymbol()
    );

    transaction.setTransactionType(
            TransactionType.SELL
    );

    transaction.setQuantity(
            request.getQuantity()
    );
    transaction.setPricePerCoin(
        currentPrice
    );
    

    transaction.setTotalAmount(
            saleAmount
    );

    transaction.setTransactionTime(
            java.time.LocalDateTime.now()
    );

    transactionRepository.save(transaction);

    return "Coin sold successfully";
}
}