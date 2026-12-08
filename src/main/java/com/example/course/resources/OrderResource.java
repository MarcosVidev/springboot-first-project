package com.example.course.resources;

import com.example.course.entities.Order;
import com.example.course.services.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

//Controller e Resource é a mesma coisa!!
@RestController
@RequestMapping("/v1/orders")
public class OrderResource {
    private final OrderService orderService;
    public OrderResource(OrderService orderService){
        this.orderService = orderService;
    }
    @GetMapping
    public ResponseEntity<List<Order>> findAll() {
        List<Order> orders = orderService.findAll();
        return ResponseEntity.ok().body(orders);
    }
    @GetMapping(value  = "/{Id}")
    public ResponseEntity<Order> findById(@PathVariable Long Id){
        Order order = orderService.findById(Id);
        return ResponseEntity.ok().body(order);
    }
}
