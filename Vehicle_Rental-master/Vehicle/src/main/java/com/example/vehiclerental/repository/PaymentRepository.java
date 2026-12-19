package com.example.vehiclerental.repository;

import com.example.vehiclerental.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment,Long> {
}
