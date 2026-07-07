package com.reservation.service;

import com.reservation.entity.Room;
import com.reservation.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomService {

    private final RoomRepository roomRepository;

    public RoomService(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    public List<Room> getAll() {
        return roomRepository.findAll();
    }

    public Room getById(Integer id) {
        return roomRepository.findById(id).orElse(null);
    }

    public Room create(Room room) {
        return roomRepository.save(room);
    }

    public void delete(Integer id) {
        roomRepository.deleteById(id);
    }
}
