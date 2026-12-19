package com.example.vehiclerental.repository;

import com.example.vehiclerental.model.Complaint;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ComplaintRepository extends JpaRepository<Complaint,Long> {
    List<Complaint> findByBookingId(Long bookingId);
    List<Complaint> findByUserId(Long userId);
}
