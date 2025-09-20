package com.example.cardatabase;

import com.example.cardatabase.entity.Car;
import com.example.cardatabase.entity.Owner;
import com.example.cardatabase.repository.CarRepository;
import com.example.cardatabase.repository.OwnerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CardatabaseApplication {

	public static void main(String[] args) {
		SpringApplication.run(CardatabaseApplication.class, args);
	}

	@Bean
	CommandLineRunner init(OwnerRepository ownerRepo, CarRepository carRepo) {
		return args -> {
			if (ownerRepo.count() == 0) {
				Owner o1 = new Owner("Jack", "Reacher");
				Owner o2 = new Owner("Oscar", "Robinson");
				ownerRepo.save(o1);
				ownerRepo.save(o2);

				Car c1 = new Car("Ford", "Mustang", "Red", "ABC-123", 2020, 35000, o1);
				Car c2 = new Car("Nissan", "Leaf", "White", "EV-777", 2022, 27000, o2);
				Car c3 = new Car("Toyota", "Corolla", "Black", "KZ-001", 2019, 15000, o2);
				carRepo.save(c1);
				carRepo.save(c2);
				carRepo.save(c3);
			}
		};
	}
}