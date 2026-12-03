package com.example2;
//package  com.example;



import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/orders")
    public List<OrderVal> getOrders() {
        return orderService.getAllOrders();
    }

    @GetMapping("/orders/{id}")
    public OrderVal getOrder(@PathVariable int id) {
        return orderService.getOrderById(id);
    }

    @PostMapping("/orders")
    public OrderVal createOrder(@RequestBody OrderVal orderInfo) {
        return orderService.createOrder(orderInfo);
    }

    @DeleteMapping("/orders/{id}")
    public boolean deleteOrder(@PathVariable int id) {
        return orderService.deleteOrder(id);
    }

    @PutMapping("/orders/{id}")
    public boolean updateOrder(@PathVariable int id, @RequestBody OrderVal newOrderData) {
        return orderService.updateOrder(id, newOrderData);
    }
}