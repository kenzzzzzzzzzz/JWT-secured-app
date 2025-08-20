package com.example.demo.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.example.demo.DTOs.RentRequest;
import com.example.demo.entity.Car;
import com.example.demo.entity.User;
import com.example.demo.repository.CarRepository;
import com.example.demo.repository.UserRepository;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final CarRepository carRepository;
    
    public UserService(UserRepository userRepository, CarRepository carRepository) {
        this.userRepository = userRepository;
        this.carRepository = carRepository;
    }
    
    public String rentCar(RentRequest rentRequest, String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        UUID carId = UUID.fromString(rentRequest.getCarId());
        Car car = carRepository.findById(carId)
                .orElseThrow(() -> new RuntimeException("Car not found"));
        
        if (!car.getAvailable()) {
            throw new RuntimeException("Car is not available for rent");
        }
        
        // Mark car as unavailable
        car.setAvailable(false);
        carRepository.save(car);
        
        return String.format("Car %s rented successfully by %s. Price per day: $%.2f", 
            car.getBrand(), username, car.getPricePerDay());
    }
    
    public List<Car> getAllCars() {
        return carRepository.findByAvailableTrue();
    }
}