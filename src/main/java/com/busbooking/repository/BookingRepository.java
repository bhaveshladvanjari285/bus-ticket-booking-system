package com.busbooking.repository;

import com.busbooking.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    
    List<Booking> findByBusIdAndStatus(Long busId, String status);

    List<Booking> findByPassengerEmailIgnoreCase(String passengerEmail);
    
    boolean existsByBusIdAndSeatNumberAndStatus(Long busId, String seatNumber, String status);
}