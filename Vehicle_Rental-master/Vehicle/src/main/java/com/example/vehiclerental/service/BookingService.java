package com.example.vehiclerental.service;

import com.example.vehiclerental.model.Booking;
import com.example.vehiclerental.repository.BookingRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingService {

    private final BookingRepository repo;

    public BookingService(BookingRepository repo) {
        this.repo = repo;
    }

    public Booking create(Booking booking) {
        // Check for overlapping bookings
        List<Booking> overlappingBookings = repo.findOverlappingBookings(
            booking.getVehicleId(), 
            booking.getStartDate(), 
            booking.getEndDate()
        );
        
        if (!overlappingBookings.isEmpty()) {
            throw new RuntimeException("Vehicle is already booked for the selected date range. Please choose different dates.");
        }
        
        return repo.save(booking);
    }

    public List<Booking> all() {
        return repo.findAll();
    }

    public List<Booking> findByUserId(Long userId) {
        return repo.findByUserId(userId);
    }

    public List<Booking> findByVehicleId(Long vehicleId) {
        return repo.findByVehicleId(vehicleId);
    }

    public boolean deleteById(Long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }
}
