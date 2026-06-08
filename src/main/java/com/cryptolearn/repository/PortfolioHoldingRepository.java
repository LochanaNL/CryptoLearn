package com.cryptolearn.repository;

import com.cryptolearn.entity.PortfolioHolding;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PortfolioHoldingRepository
        extends JpaRepository<PortfolioHolding, Long> {

    List<PortfolioHolding> findByUserId(Long userId);

    PortfolioHolding findByUserIdAndCoinSymbol(
            Long userId,
            String coinSymbol
    );
}