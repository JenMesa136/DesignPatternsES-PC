package com.cart.checkout.service.strategy;

import com.cart.checkout.domain.PaymentRequest;
import com.cart.checkout.domain.PaymentResponse;

public interface PaymentStrategy {

    PaymentResponse pay(PaymentRequest request);
}
