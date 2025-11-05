package com.cart.checkout.service;

import com.cart.checkout.domain.PaymentMethod;
import com.cart.checkout.domain.PaymentRequest;
import com.cart.checkout.domain.PaymentResponse;
import com.cart.checkout.service.strategy.PaymentStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CheckoutService {

    private final Map<String, PaymentStrategy> paymentStrategies;

    public PaymentResponse checkout(PaymentRequest request) {

        PaymentStrategy strategy = resolve(request.getMethod());
        return strategy.pay(request);
    }

    private PaymentStrategy resolve(PaymentMethod method) {

        return Optional.ofNullable(paymentStrategies.get(method.name()))
                .orElseThrow(() -> new IllegalArgumentException("Unsupported method: " + method));
    }

}
