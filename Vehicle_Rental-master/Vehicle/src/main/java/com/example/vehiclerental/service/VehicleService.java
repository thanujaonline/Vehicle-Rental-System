package com.example.vehiclerental.service;

import com.example.vehiclerental.model.Vehicle;
import com.example.vehiclerental.model.Booking;
import com.example.vehiclerental.repository.VehicleRepository;
import com.example.vehiclerental.repository.BookingRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class VehicleService {

    private final VehicleRepository repo;
    private final BookingRepository bookingRepo;

    public VehicleService(VehicleRepository repo, BookingRepository bookingRepo) {
        this.repo = repo;
        this.bookingRepo = bookingRepo;
    }

    // ✅ Get all vehicles with availability status
    public List<Vehicle> getAll() {
        List<Vehicle> vehicles = repo.findAll();
        // Update availability for each vehicle
        vehicles.forEach(this::updateVehicleAvailability);
        return vehicles;
    }

    // ✅ Check if vehicle is available today
    public boolean isVehicleAvailableToday(Long vehicleId) {
        LocalDate today = LocalDate.now();
        List<Booking> activeBookings = bookingRepo.findOverlappingBookings(vehicleId, today, today);
        return activeBookings.isEmpty();
    }

    // ✅ Update vehicle availability based on current bookings
    private void updateVehicleAvailability(Vehicle vehicle) {
        boolean isAvailable = isVehicleAvailableToday(vehicle.getId());
        vehicle.setAvailable(isAvailable);
    }

    // ✅ Get vehicle by ID
    public Optional<Vehicle> getById(Long id) {
        return repo.findById(id);
    }

    // ✅ Add new vehicle
    public Vehicle add(Vehicle v) {
        return repo.save(v);
    }

    // ✅ Update existing vehicle
    public Optional<Vehicle> update(Long id, Vehicle updated) {
        return repo.findById(id).map(existing -> {
            existing.setBrand(updated.getBrand());
            existing.setModel(updated.getModel());
            existing.setPrice(updated.getPrice());
            existing.setAvailable(updated.isAvailable());
            existing.setVehicleType(updated.getVehicleType());
            existing.setFacilities(updated.getFacilities());
            existing.setLocation(updated.getLocation());
            existing.setOwner(updated.getOwner()); // Assuming Vehicle has an owner field mapped to User
            return repo.save(existing);
        });
    }

    // ✅ Delete vehicle by ID
    public boolean delete(Long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }
}
