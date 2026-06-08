package com.cryptolearn.repository;

import com.cryptolearn.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TransactionRepository
        extends JpaRepository<Transaction, Long> {
List<Transaction> findByUserIdOrderByTransactionTimeDesc(
        Long userId
);
}