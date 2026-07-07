package com.reservation.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.reservation.entity.Manager;

public interface ManagerRepository extends JpaRepository<Manager, String> {
}
