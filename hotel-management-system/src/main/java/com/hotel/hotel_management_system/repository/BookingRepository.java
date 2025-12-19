package com.hotel.hotel_management_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hotel.hotel_management_system.model.Booking;

public interface BookingRepository extends JpaRepository<Booking, Integer> {
}
