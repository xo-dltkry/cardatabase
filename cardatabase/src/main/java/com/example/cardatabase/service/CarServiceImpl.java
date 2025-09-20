package com.example.cardatabase.service;

import com.example.cardatabase.entity.Car;
import com.example.cardatabase.repository.CarRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CarServiceImpl implements CarService {

    private final CarRepository repo;

    public CarServiceImpl(CarRepository repo) {
        this.repo = repo; // конструкторная DI, как рекомендует методичка
    }

    @Override
    public List<Car> findAll() { return repo.findAll(); }

    @Override
    public Car findById(Long id) {
        return repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Car not found: " + id));
    }

    @Override
    public Car create(Car car) { return repo.save(car); }

    @Override
    public Car update(Long id, Car car) {
        Car existing = findById(id);
        existing.setBrand(car.getBrand());
        existing.setModel(car.getModel());
        existing.setColor(car.getColor());
        existing.setRegisterNumber(car.getRegisterNumber());
        existing.setYear(car.getYear());
        existing.setPrice(car.getPrice());
        existing.setOwner(car.getOwner());
        return repo.save(existing);
    }

    @Override
    public void delete(Long id) { repo.deleteById(id); }
}