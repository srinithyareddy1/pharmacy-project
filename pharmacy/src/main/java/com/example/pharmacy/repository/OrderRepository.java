package com.example.pharmacy.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.pharmacy.entity.Order;
import com.example.pharmacy.entity.User;

public interface OrderRepository extends JpaRepository<Order, Long>{
    List<Order> findByUser(User user);
    
}
