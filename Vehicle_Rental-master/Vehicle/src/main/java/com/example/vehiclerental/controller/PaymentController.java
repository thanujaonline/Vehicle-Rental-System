package com.example.vehiclerental.controller;

import com.example.vehiclerental.model.Payment;
import com.example.vehiclerental.model.Booking;
import com.example.vehiclerental.repository.PaymentRepository;
import com.example.vehiclerental.repository.BookingRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/payments")
@CrossOrigin(origins = "*")
public class PaymentController {

    private final PaymentRepository paymentRepo;
    private final BookingRepository bookingRepo;

    public PaymentController(PaymentRepository paymentRepo, BookingRepository bookingRepo) {
        this.paymentRepo = paymentRepo;
        this.bookingRepo = bookingRepo;
    }

    @PostMapping
    public ResponseEntity<?> pay(@RequestBody Payment payment) {
        // Check if booking exists
        Booking booking = bookingRepo.findById(payment.getBookingId()).orElse(null);
        if (booking == null) {
            return ResponseEntity.badRequest().body("Invalid booking ID");
        }

        // Set payment date to current timestamp
        payment.setPaymentDate(LocalDateTime.now());
        // Mark payment as completed
        payment.setStatus("COMPLETED");
        return ResponseEntity.ok(paymentRepo.save(payment));
    }

    @GetMapping
    @CrossOrigin(origins = "*")
    public ResponseEntity<?> getAllPayments() {
        return ResponseEntity.ok(paymentRepo.findAll());
    }
}
