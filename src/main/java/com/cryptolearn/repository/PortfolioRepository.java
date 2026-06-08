package com.cryptolearn.repository;

import com.cryptolearn.entity.Portfolio;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PortfolioRepository
        extends JpaRepository<Portfolio, Long> {

}