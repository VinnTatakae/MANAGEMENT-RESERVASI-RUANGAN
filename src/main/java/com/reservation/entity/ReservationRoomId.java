package com.reservation.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class ReservationRoomId implements Serializable {

    @Column(name = "id_reservation")
    private String reservationId;

    @Column(name = "id_room")
    private Integer roomId;

    public ReservationRoomId() {}

    public ReservationRoomId(String reservationId, Integer roomId) {
        this.reservationId = reservationId;
        this.roomId = roomId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ReservationRoomId)) return false;
        ReservationRoomId that = (ReservationRoomId) o;
        return Objects.equals(reservationId, that.reservationId)
                && Objects.equals(roomId, that.roomId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(reservationId, roomId);
    }
}
