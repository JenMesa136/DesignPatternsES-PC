package com.cart.checkout.service.strategy.impl;

import com.cart.checkout.domain.PaymentRequest;
import com.cart.checkout.domain.PaymentResponse;
import com.cart.checkout.service.strategy.PaymentStrategy;
import org.springframework.stereotype.Component;

@Component("CREDIT_CARD")
public class CreditCardPaymentStrategy implements PaymentStrategy {

    @Override
    public PaymentResponse pay(PaymentRequest request) {

        return PaymentResponse.builder()
                .approved(true)
                .authorizationCode("PP-97fe1d2a-1a63-4d6c-9e27-cb8f46bcb0ad")
                .message("Message: Payment completed successfully with credit card")
                .build();

    }
}
