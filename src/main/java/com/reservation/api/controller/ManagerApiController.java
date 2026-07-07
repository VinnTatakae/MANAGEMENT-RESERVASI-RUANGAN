package com.reservation.api.controller;

import com.reservation.entity.Manager;
import com.reservation.repository.ManagerRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/manager")
public class ManagerApiController {

    private final ManagerRepository repository;

    public ManagerApiController(ManagerRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Manager> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Manager getById(@PathVariable String id) {
        return repository.findById(id).orElse(null);
    }

    @PostMapping
    public Manager create(@RequestBody Manager manager) {
        return repository.save(manager);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        repository.deleteById(id);
    }
}
