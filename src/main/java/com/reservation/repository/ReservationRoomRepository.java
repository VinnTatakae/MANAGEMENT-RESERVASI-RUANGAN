package com.reservation.repository;

import com.reservation.entity.ReservationRoom;
import com.reservation.entity.ReservationRoomId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservationRoomRepository
        extends JpaRepository<ReservationRoom, ReservationRoomId> {
}
