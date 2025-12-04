package ru.netology.controller;

import org.springframework.web.bind.annotation.*;
import ru.netology.model.Order;
import ru.netology.model.OrderItem;
import java.util.Arrays;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @GetMapping("/by-user/{userId}")
    public Order getOrdersByUser(@PathVariable Long userId) {

        Order order = new Order();
        order.setId(1L);
        order.setUserId(userId);
        order.setAmount(2999.99);
        order.setCurrency("RUB");

        OrderItem item1 = new OrderItem();
        item1.setProductName("Ноутбук");
        item1.setQuantity(1);

        OrderItem item2 = new OrderItem();
        item2.setProductName("Мышь");
        item2.setQuantity(2);

        order.setItems(Arrays.asList(item1, item2));

        return order;
    }
}