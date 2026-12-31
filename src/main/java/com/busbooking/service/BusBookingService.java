package com.busbooking.service;

import com.busbooking.model.Booking;
import com.busbooking.model.Bus;
import com.busbooking.repository.BookingRepository;
import com.busbooking.repository.BusRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BusBookingService {

    private final BusRepository busRepository;
    private final BookingRepository bookingRepository;

    public BusBookingService(BusRepository busRepository, BookingRepository bookingRepository) {
        this.busRepository = busRepository;
        this.bookingRepository = bookingRepository;
    }

    public Bus addBus(Bus bus) {
        bus.setAvailableSeats(bus.getTotalSeats());
        return busRepository.save(bus);
    }

        public List<Bus> getAllBuses() {
        return busRepository.findAll();
    }

    public List<Bus> searchBuses(String source, String destination, LocalDate date) {
        return busRepository.findBySourceIgnoreCaseAndDestinationIgnoreCaseAndTravelDate(source, destination, date);
    }

    public List<String> getBookedSeats(Long busId) {
        return bookingRepository.findByBusIdAndStatus(busId, "CONFIRMED")
                .stream()
                .map(Booking::getSeatNumber)
                .collect(Collectors.toList());
    }

    @Transactional
    public Booking bookTicket(Long busId, String passengerName, String passengerEmail, String seatNumber) {
        Bus bus = busRepository.findById(busId)
                .orElseThrow(() -> new RuntimeException("Bus not found with ID: " + busId));

        if (bus.getAvailableSeats() <= 0) {
            throw new RuntimeException("No seats available on this bus!");
        }

        if (bookingRepository.existsByBusIdAndSeatNumberAndStatus(busId, seatNumber, "CONFIRMED")) {
            throw new RuntimeException("Seat " + seatNumber + " is already booked!");
        }

        bus.setAvailableSeats(bus.getAvailableSeats() - 1);
        busRepository.save(bus);

        Booking booking = new Booking();
        booking.setBusId(busId);
        booking.setPassengerName(passengerName);
        booking.setPassengerEmail(passengerEmail);
        booking.setSeatNumber(seatNumber);
        booking.setAmountPaid(bus.getPrice());
        booking.setStatus("CONFIRMED");
        booking.setBookingTime(LocalDateTime.now());

        return bookingRepository.save(booking);
    }

    public List<Booking> getBookingsByEmail(String email) {
        return bookingRepository.findByPassengerEmailIgnoreCase(email);
    }

        @Transactional
    public Booking cancelBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found!"));

        if ("CANCELLED".equals(booking.getStatus())) {
            throw new RuntimeException("Booking is already cancelled!");
        }

        booking.setStatus("CANCELLED");

        Bus bus = busRepository.findById(booking.getBusId()).orElse(null);
        if (bus != null) {
            bus.setAvailableSeats(bus.getAvailableSeats() + 1);
            busRepository.save(bus);
        }

        return bookingRepository.save(booking);
    }
}