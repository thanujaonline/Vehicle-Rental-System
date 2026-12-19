package com.example.vehiclerental.service;

import com.example.vehiclerental.model.Complaint;
import com.example.vehiclerental.repository.ComplaintRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ComplaintService {
    private final ComplaintRepository repo;
    public ComplaintService(ComplaintRepository repo){this.repo=repo;}
    public Complaint submit(Complaint c){ return repo.save(c); }
    public List<Complaint> all(){ return repo.findAll(); }
    public Optional<Complaint> find(Long id){ return repo.findById(id); }
    public List<Complaint> findByBookingId(Long bookingId){ return repo.findByBookingId(bookingId); }
    public List<Complaint> findByUserId(Long userId){ return repo.findByUserId(userId); }
    public void delete(Long id) {
        repo.deleteById(id);
    }

}
