package com.example.payment.controller;

import com.example.payment.service.Cashier;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final Cashier cashier;

    public PaymentController(Cashier cashier) {
        this.cashier = cashier;
    }

    @PostMapping
    public String processPayment() {
        return cashier.pay();
    }
}
