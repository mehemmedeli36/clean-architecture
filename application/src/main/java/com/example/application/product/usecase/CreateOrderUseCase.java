package com.example.application.product.usecase;

import java.util.ArrayList;
import java.util.List;

import com.example.application.product.command.CreateOrderCommand;
import com.example.order.Order;
import com.example.order.OrderItem;
import com.example.order.OrderRepository;
import com.example.product.Product;
import com.example.product.ProductRepository;

public class CreateOrderUseCase {

    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;

    public CreateOrderUseCase(ProductRepository productRepository,
                              OrderRepository orderRepository) {
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
    }

    public Order execute(CreateOrderCommand command) {

        List<OrderItem> items = new ArrayList<>();
        double total = 0;

        for (CreateOrderCommand.OrderItemInput input : command.items()) {
            Product product = productRepository.findById(input.productId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            if (product.getStock() < input.quantity()) {
                throw new RuntimeException("Not enough stock for " + product.getName());
            }

            // Reduce stock
            product.setStock(product.getStock() - input.quantity());
            productRepository.save(product);

            OrderItem item = new OrderItem();
            item.setProductId(product.getId());
            item.setQuantity(input.quantity());
            item.setPrice(product.getPrice());

            items.add(item);

            total += product.getPrice() * input.quantity();
        }

        Order order = new Order();
        order.setUserId(command.userId());
        order.setItems(items);
        order.setTotalPrice(total);

        return orderRepository.save(order);
    }
}
