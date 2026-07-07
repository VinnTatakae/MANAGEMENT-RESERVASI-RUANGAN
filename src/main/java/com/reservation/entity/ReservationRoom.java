package com.reservation.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "reservation_room")
public class ReservationRoom {

    @EmbeddedId
    private ReservationRoomId id;

    @ManyToOne
    @MapsId("reservationId")
    @JoinColumn(name = "id_reservation")
    private Reservation reservation;

    @ManyToOne
    @MapsId("roomId")
    @JoinColumn(name = "id_room")
    private Room room;

    public ReservationRoom() {}

    public ReservationRoom(Reservation reservation, Room room) {
        this.reservation = reservation;
        this.room = room;
        this.id = new ReservationRoomId(
                reservation.getIdReservation(),
                room.getIdRoom()
        );
    }
}
