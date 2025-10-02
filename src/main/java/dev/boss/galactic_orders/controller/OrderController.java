package dev.boss.galactic_orders.controller;

import dev.boss.galactic_orders.model.Order;
import dev.boss.galactic_orders.service.OrderProducer;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderProducer orderProducer;

    public OrderController(OrderProducer orderProducer) {
        this.orderProducer = orderProducer;
    }

    @PostMapping
    public String createOrder(@RequestBody Order order) {
        String payload = "Order{id=" + UUID.randomUUID() +
                ", item=" + order.getItem() +
                ", quantity=" + order.getQuantity() + "}";
        orderProducer.sendMessage(payload);
        return "Order sent to Kafka: " + payload;
    }
}
