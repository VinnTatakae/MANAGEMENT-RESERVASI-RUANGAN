package com.reservation.api.controller;

import com.reservation.entity.Pelanggan;
import com.reservation.repository.PelangganRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pelanggan")
public class PelangganApiController {

    private final PelangganRepository repository;

    public PelangganApiController(PelangganRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Pelanggan> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Pelanggan getById(@PathVariable String id) {
        return repository.findById(id).orElse(null);
    }

    @PostMapping
    public Pelanggan create(@RequestBody Pelanggan pelanggan) {
        return repository.save(pelanggan);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        repository.deleteById(id);
    }
}
