package com.soulwil.orderservice.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.List;

public record OrderRequest(
        @NotNull(message = "User Id is required")
        @Positive(message = "User Id must be positive")
        Long userId,

        @NotEmpty(message = "Order must contain at least one item")
        List<@Valid OrderItemRequest> items) {
}
