package com.cart.checkout.domain;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class PaymentRequest {

    String orderId;
    BigDecimal amount;
    String currency;
    PaymentMethod method;
    String reference;
}
