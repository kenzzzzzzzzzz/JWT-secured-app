package com.example.demo.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.DTOs.RentRequest;
import com.example.demo.entity.Car;
import com.example.demo.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/user/cars")
public class UserController {
    
    private final UserService userService;
    
    public UserController(UserService userService) {
        this.userService = userService;
    }
    
    // Get all cars
    @GetMapping
    public ResponseEntity<List<Car>> getAllCars() {
        List<Car> cars = userService.getAllCars();
        return ResponseEntity.ok(cars);
    }
    
    // Rent car
    @PostMapping("/rent")
    public ResponseEntity<String> rentCar(
            @Valid @RequestBody RentRequest rentRequest,
            Authentication authentication) {
        String username = authentication.getName();
        String result = userService.rentCar(rentRequest, username);
        return ResponseEntity.ok(result);
    }
}
