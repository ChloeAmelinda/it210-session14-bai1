package org.example.bai1.controller;

import lombok.RequiredArgsConstructor;
import org.example.bai1.repository.ITransactionRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transaction")
@RequiredArgsConstructor
public class TransactionController {

    private final ITransactionRepository transactionRepository;

    @PostMapping("/pay")
    public String pay(@RequestParam Long orderId,
                      @RequestParam Long walletId,
                      @RequestParam double amount) {

        try {
            transactionRepository.processPayment(orderId, walletId, amount);
            return "Thanh toán thành công";
        } catch (Exception e) {
            return "Thanh toán thất bại";
        }
    }
}
