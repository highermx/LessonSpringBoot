package com.example.payment.service;

import org.springframework.stereotype.Component;
import java.util.Random;

@Component
public class RubCashier implements Cashier {
    private final Random random = new Random();

    @Override
    public String pay() {
        return random.nextInt(1000) + " RUB";
    }
}
