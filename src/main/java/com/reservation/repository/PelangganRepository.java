package com.reservation.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.reservation.entity.Pelanggan;

public interface PelangganRepository extends JpaRepository<Pelanggan, String> {
}
