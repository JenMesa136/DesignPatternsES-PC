package com.cart.checkout.service.strategy.impl;

import com.cart.checkout.domain.PaymentRequest;
import com.cart.checkout.domain.PaymentResponse;
import com.cart.checkout.service.strategy.PaymentStrategy;
import org.springframework.stereotype.Component;

@Component("PAYPAL")
public class PayPalPaymentStrategy implements PaymentStrategy {

    @Override
    public PaymentResponse pay(PaymentRequest request) {

        return PaymentResponse.builder()
                .approved(true)
                .authorizationCode("QQ-97fe1d2a-1a63-4d6c-9e27-cb8f46bcb034")
                .message("Message: Payment completed successfully with PayPal")
                .build();

    }
}
