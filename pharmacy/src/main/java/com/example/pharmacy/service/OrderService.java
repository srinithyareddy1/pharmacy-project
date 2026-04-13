package com.example.pharmacy.service;

import com.example.pharmacy.entity.*;
import com.example.pharmacy.repository.*;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.time.LocalDateTime;
import java.util.List;

import javax.management.RuntimeErrorException;


@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final MedicineRepository medicineRepository;
    private final EmailService emailService;


    private OrderService(OrderRepository orderRepository,UserRepository userRepository,MedicineRepository medicineRepository,EmailService emailService){
        this.orderRepository=orderRepository;
        this.userRepository=userRepository;
        this.medicineRepository=medicineRepository;
        this.emailService=emailService;

        
    }
    public String placeOrder(Long userId, Long medicineId, int quantity, MultipartFile file) {

    // 1. Get user & medicine
    User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));

    Medicine medicine = medicineRepository.findById(medicineId)
            .orElseThrow(() -> new RuntimeException("Medicine not found"));

    // 2. Check stock
    if (medicine.getStock() < quantity) {
        throw new RuntimeException("Insufficient stock");
    }

    // 3. Reduce stock
    medicine.setStock(medicine.getStock() - quantity);
    medicineRepository.save(medicine);

    String filePath = null; // 🔥 important

    // 4. Handle prescription ONLY IF provided
    if (file != null && !file.isEmpty()) {

        String uploadDir = System.getProperty("user.dir") + "/uploads/";

        // Create folder if not exists
        File folder = new File(uploadDir);
        if (!folder.exists()) {
            folder.mkdirs();
        }

        try {
            filePath = uploadDir + file.getOriginalFilename();
            file.transferTo(new File(filePath));
            System.out.println("File saved at: " + filePath);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("File upload failed");
        }
    }

    // 5. Create order
    Order order = new Order();
    order.setUser(user);
    order.setMedicine(medicine);
    order.setQuantity(quantity);
    order.setPrescriptionPath(filePath); // ✅ null if no file
    order.setOrderDate(LocalDateTime.now()); // 🔥 NEW LINE


    orderRepository.save(order);

    // 6. Send email
    emailService.sendEmail(
            user.getEmail(),
            "Order Confirmation",
            "Your order has been placed successfully"
    );

    return "Order placed successfully ✅";
}
 // ✅ ORDER HISTORY
    public List<Order> getOrderHistory(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return orderRepository.findByUser(user);
    }
     public String reorder(Long orderId) {

        Order oldOrder = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        Medicine medicine = oldOrder.getMedicine();
        

        // Check stock again
        if (medicine.getStock() < oldOrder.getQuantity()) {
            throw new RuntimeException("Insufficient stock for reorder");
        }

        // Reduce stock
        medicine.setStock(medicine.getStock() - oldOrder.getQuantity());
        medicineRepository.save(medicine);

        // Create new order
        Order newOrder = new Order();
        newOrder.setUser(oldOrder.getUser());
        newOrder.setMedicine(oldOrder.getMedicine());
        newOrder.setQuantity(oldOrder.getQuantity());
        newOrder.setPrescriptionPath(oldOrder.getPrescriptionPath());
        newOrder.setOrderDate(LocalDateTime.now());

        orderRepository.save(newOrder);

        return "Re-order successful ✅";
    }
    
}
