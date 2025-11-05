package com.cart.checkout.controller;


import com.cart.checkout.domain.PaymentRequest;
import com.cart.checkout.domain.PaymentResponse;
import com.cart.checkout.service.CheckoutService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class CheckoutController {

    private final CheckoutService checkoutService;

    @GetMapping("checkout")
    ResponseEntity<PaymentResponse> checkout(
            @ModelAttribute PaymentRequest paymentRequest
    ) {

        return ResponseEntity
                .ok(checkoutService.checkout(paymentRequest));
    }
}
