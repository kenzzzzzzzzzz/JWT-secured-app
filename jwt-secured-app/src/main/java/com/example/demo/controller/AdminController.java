package com.example.demo.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.DTOs.CarRequest;
import com.example.demo.entity.Car;
import com.example.demo.service.AdminService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    
    private final AdminService adminService;
    
    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }
    
    // Add car
    @PostMapping("/cars")
    public ResponseEntity<Car> addCar(@Valid @RequestBody CarRequest carRequest) {
        Car car = adminService.addCar(carRequest);
        return ResponseEntity.ok(car);
    }
    
    // Delete car
    @DeleteMapping("/cars/{carId}")
    public ResponseEntity<String> deleteCar(@PathVariable UUID carId) {
        adminService.deleteCar(carId);
        return ResponseEntity.ok("Car deleted successfully");
    }
    
    // Get all cars
    @GetMapping("/cars")
    public ResponseEntity<List<Car>> getAllCars() {
        List<Car> cars = adminService.getAllCars();
        return ResponseEntity.ok(cars);
    }
}
