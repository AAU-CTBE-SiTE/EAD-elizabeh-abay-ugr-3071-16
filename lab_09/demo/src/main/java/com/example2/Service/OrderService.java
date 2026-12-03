package com.example2;

//package  com.example;


import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }


    private OrderVal toOrderVal(Order order) {
        return new OrderVal(
                order.getId(),
                order.getAmount(),
                order.getCustomerId(),
                order.getTotalPrice()
        );
    }

    public List<OrderVal> getAllOrders() {
        return orderRepository.findAll().stream()
                .map(order -> toOrderVal(order))
                .toList();
    }


    public OrderVal getOrderById(int id) {
        Optional<Order> orderOptional = orderRepository.findById(id);
        Order order = orderOptional.orElseGet(Order::new);
        return toOrderVal(order);
    }

    public OrderVal createOrder(OrderVal orderInfo) {
        Order newOrder = new Order(
                null,
                orderInfo.amount,
                orderInfo.customerId,
                orderInfo.totalPrice
        );
        Order savedOrder = orderRepository.save(newOrder);
        return toOrderVal(savedOrder);
    }

    public boolean deleteOrder(int id) {
        if (orderRepository.existsById(id)) {
            orderRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public boolean updateOrder(int id, OrderVal orderInfo) {
        Optional<Order> optionalOrder = orderRepository.findById(id);
        if (optionalOrder.isPresent()) {
            Order newOrder = new Order(orderInfo.id , orderInfo.amount , orderInfo.customerId , orderInfo.totalPrice);
            Order order = optionalOrder.get();
            order.setAmount(newOrder.getAmount());
            order.setCustomerId(newOrder.getCustomerId());
            order.setTotalPrice(newOrder.getTotalPrice());
            orderRepository.save(order);
            return true;
        }
        return false;
    }
}
