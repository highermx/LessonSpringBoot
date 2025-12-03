package com.example.payment.config;

import com.example.payment.service.RubCashier;
import com.example.payment.service.UsdCashier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PaymentConfig {

    @Bean
    @ConditionalOnProperty(name = "payment.currency", havingValue = "rub")
    public RubCashier rubCashier() {
        return new RubCashier();
    }

    @Bean
    @ConditionalOnProperty(name = "payment.currency", havingValue = "usd")
    public UsdCashier usdCashier() {
        return new UsdCashier();
    }
}
