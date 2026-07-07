-- =========================================================
-- Room Reservation System
-- Clean SQL Dump (Spring Boot JPA Friendly)
-- =========================================================

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+07:00";

-- =========================================================
-- DATABASE
-- =========================================================
CREATE DATABASE IF NOT EXISTS room_reservation;
USE room_reservation;

-- =========================================================
-- MASTER TABLES
-- =========================================================

-- =========================
-- PELANGGAN
-- =========================
CREATE TABLE pelanggan (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nama VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    telepon VARCHAR(20),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- =========================
-- MANAGER
-- =========================
CREATE TABLE manager (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nama VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    telepon VARCHAR(20),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- =========================
-- ROOM
-- =========================
CREATE TABLE room (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    room_name VARCHAR(100) NOT NULL,
    capacity INT NOT NULL,
    location VARCHAR(100),
    status VARCHAR(20) DEFAULT 'AVAILABLE'
);

-- =========================================================
-- TRANSACTION TABLE
-- =========================================================

-- =========================
-- RESERVATION
-- =========================
CREATE TABLE reservation (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    pelanggan_id BIGINT NOT NULL,
    manager_id BIGINT,
    start_time DATETIME NOT NULL,
    end_time DATETIME NOT NULL,
    status VARCHAR(20) DEFAULT 'PENDING',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_reservation_pelanggan
        FOREIGN KEY (pelanggan_id)
        REFERENCES pelanggan(id)
        ON DELETE CASCADE,

    CONSTRAINT fk_reservation_manager
        FOREIGN KEY (manager_id)
        REFERENCES manager(id)
        ON DELETE SET NULL
);

-- =========================================================
-- DETAIL TABLE
-- =========================================================

-- =========================
-- RESERVATION_ROOM
-- =========================
CREATE TABLE reservation_room (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    reservation_id BIGINT NOT NULL,
    room_id BIGINT NOT NULL,

    CONSTRAINT fk_rr_reservation
        FOREIGN KEY (reservation_id)
        REFERENCES reservation(id)
        ON DELETE CASCADE,

    CONSTRAINT fk_rr_room
        FOREIGN KEY (room_id)
        REFERENCES room(id)
        ON DELETE CASCADE
);

COMMIT;
