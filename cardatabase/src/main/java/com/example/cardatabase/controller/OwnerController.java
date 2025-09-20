package com.example.cardatabase.controller;

import com.example.cardatabase.entity.Owner;
import com.example.cardatabase.repository.OwnerRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/owners")
public class OwnerController {
    private final OwnerRepository repo;

    public OwnerController(OwnerRepository repo) { this.repo = repo; }

    @GetMapping public List<Owner> all() { return repo.findAll(); }
    @PostMapping public Owner create(@RequestBody Owner o) { return repo.save(o); }
}