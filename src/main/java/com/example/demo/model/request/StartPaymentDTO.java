package com.example.demo.model.request;

import com.fasterxml.jackson.annotation.JsonProperty;

public record StartPaymentDTO(
        Double amount,
        String currency,
        @JsonProperty("customer-id") String customerId
) {
}
