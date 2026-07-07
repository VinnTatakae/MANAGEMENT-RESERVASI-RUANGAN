package com.reservation.api.controller;

import com.reservation.entity.Room;
import com.reservation.repository.RoomRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/room")
public class RoomApiController {

    private final RoomRepository repository;

    public RoomApiController(RoomRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Room> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Room getById(@PathVariable Integer id) {
        return repository.findById(id).orElse(null);
    }

    @PostMapping
    public Room create(@RequestBody Room room) {
        return repository.save(room);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        repository.deleteById(id);
    }
}
