package com.busbooking.controller;

import com.busbooking.model.Booking;
import com.busbooking.model.Bus;
import com.busbooking.service.BusBookingService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class BusBookingController {

    private final BusBookingService service;

    public BusBookingController(BusBookingService service) {
        this.service = service;
    }

    @PostMapping("/buses")
    public Bus addBus(@RequestBody Bus bus) {
        return service.addBus(bus);
    }

    @GetMapping("/buses")
    public List<Bus> getAllBuses() {
        return service.getAllBuses();
    }

    @GetMapping("/buses/search")
    public List<Bus> searchBuses(
            @RequestParam String source,
            @RequestParam String destination,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return service.searchBuses(source, destination, date);
    }

    @GetMapping("/buses/{busId}/booked-seats")
    public List<String> getBookedSeats(@PathVariable Long busId) {
        return service.getBookedSeats(busId);
    }

    @PostMapping("/bookings")
    public ResponseEntity<?> bookTicket(@RequestBody Map<String, Object> payload) {
        try {
            Long busId = Long.valueOf(payload.get("busId").toString());
            String passengerName = payload.get("passengerName").toString();
            String passengerEmail = payload.get("passengerEmail").toString();
            String seatNumber = payload.get("seatNumber").toString();

            Booking booking = service.bookTicket(busId, passengerName, passengerEmail, seatNumber);
            return ResponseEntity.ok(booking);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/bookings")
    public List<Booking> getBookings(@RequestParam String email) {
        return service.getBookingsByEmail(email);
    }

    @PutMapping("/bookings/{bookingId}/cancel")
    public ResponseEntity<?> cancelBooking(@PathVariable Long bookingId) {
        try {
            return ResponseEntity.ok(service.cancelBooking(bookingId));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}