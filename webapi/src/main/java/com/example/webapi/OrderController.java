package com.example.webapi;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.application.product.command.CreateOrderCommand;
import com.example.application.product.usecase.CreateOrderUseCase;
import com.example.order.Order;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final CreateOrderUseCase createOrderUseCase;

    public OrderController(CreateOrderUseCase createOrderUseCase) {
        this.createOrderUseCase = createOrderUseCase;
    }

    @PostMapping
    public Order createOrder(@RequestBody CreateOrderCommand cmd) {
        return createOrderUseCase.execute(cmd);
    }
}
