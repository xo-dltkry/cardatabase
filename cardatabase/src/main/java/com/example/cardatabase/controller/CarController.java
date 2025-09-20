package com.example.cardatabase.controller;

import com.example.cardatabase.entity.Car;
import com.example.cardatabase.repository.OwnerRepository;
import com.example.cardatabase.service.CarService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cars")
public class CarController {

    private final CarService carService;
    private final OwnerRepository ownerRepository;

    public CarController(CarService carService, OwnerRepository ownerRepository) {
        this.carService = carService;
        this.ownerRepository = ownerRepository;
    }

    @GetMapping
    public List<Car> getAll() { return carService.findAll(); }

    @GetMapping("/{id}")
    public Car getOne(@PathVariable Long id) { return carService.findById(id); }

    @PostMapping
    public Car create(@RequestBody Car car) {
        return carService.create(car);
    }

    @PutMapping("/{id}")
    public Car update(@PathVariable Long id, @RequestBody Car car) {
        return carService.update(id, car);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { carService.delete(id); }
}