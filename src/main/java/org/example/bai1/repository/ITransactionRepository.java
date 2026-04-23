package org.example.bai1.repository;

public interface ITransactionRepository {
    void processPayment(Long orderId, Long walletId, double amount);

}

