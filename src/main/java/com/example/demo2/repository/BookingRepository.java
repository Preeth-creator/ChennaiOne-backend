package com.example.demo2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo2.model.Booking;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    // no code needed here
}
