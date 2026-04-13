package com.example.pharmacy.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.pharmacy.entity.Medicine;

public interface MedicineRepository extends JpaRepository<Medicine, Long>{
    List<Medicine> findByCategory(String category);
    List<Medicine> findByNameContainingIgnoreCase(String name);
}
