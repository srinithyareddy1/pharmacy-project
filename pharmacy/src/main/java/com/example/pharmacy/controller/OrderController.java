package com.example.pharmacy.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.bind.annotation.CrossOrigin;


import com.example.pharmacy.entity.Order;
import com.example.pharmacy.service.OrderService;
@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;
     
    public OrderController(OrderService orderService){
        this.orderService=orderService;
    }
    
    @PostMapping
    public String placeOrder(
        @RequestParam Long userId,
        @RequestParam Long medicineId,
        @RequestParam int quantity,
        @RequestParam(value = "file",required = false)MultipartFile file){
           return orderService.placeOrder(userId, medicineId, quantity, file) ;
        
    

}
@GetMapping("/history/{userId}")
public List<Order> getHistory(@PathVariable Long userId) {
    return orderService.getOrderHistory(userId);
}@PostMapping("/reorder/{orderId}")
public String reorder(@PathVariable Long orderId) {
    return orderService.reorder(orderId);
}

}
