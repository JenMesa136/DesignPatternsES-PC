package com.cart.checkout.domain;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class PaymentResponse {

    boolean approved;
    String authorizationCode;
    String message;
}
