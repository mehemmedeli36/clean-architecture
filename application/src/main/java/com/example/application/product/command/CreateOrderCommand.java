package com.example.application.product.command;

import java.util.List;

public record CreateOrderCommand(
        Long userId,
        List<OrderItemInput> items
) {
    public record OrderItemInput(Long productId, int quantity) {}
}