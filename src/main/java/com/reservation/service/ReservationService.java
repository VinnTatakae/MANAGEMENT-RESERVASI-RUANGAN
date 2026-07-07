package com.reservation.service;

import com.reservation.entity.Reservation;
import com.reservation.repository.ReservationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReservationService {

    private final ReservationRepository repository;

    public ReservationService(ReservationRepository repository) {
        this.repository = repository;
    }

    public List<Reservation> getAll() {
        return repository.findAll();
    }

    public Reservation getById(String id) {
        return repository.findById(id).orElse(null);
    }

    public Reservation create(Reservation reservation) {
        return repository.save(reservation);
    }

    public void delete(String id) {
        repository.deleteById(id);
    }
}
