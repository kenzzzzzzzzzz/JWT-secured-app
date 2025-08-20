package com.example.demo.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.example.demo.DTOs.CarRequest;
import com.example.demo.entity.Car;
import com.example.demo.repository.CarRepository;

@Service
public class AdminService {
    
    private final CarRepository carRepository;
    
    public AdminService(CarRepository carRepository) {
        this.carRepository = carRepository;
    }
    
    public Car addCar(CarRequest carRequest) {
        Car car = new Car();
        car.setBrand(carRequest.getBrand());
        car.setPricePerDay(carRequest.getPricePerDay());
        car.setAvailable(true);
        
        return carRepository.save(car);
    }
    
    public List<Car> getAllCars() {
        return carRepository.findAll();
    }
    
    public Car getCarById(UUID carId) {
        return carRepository.findById(carId)
                .orElseThrow(() -> new RuntimeException("Car not found"));
    }
    
    public void deleteCar(UUID carId) {
        carRepository.deleteById(carId);
    }
}
