package com.example.vehiclerental.controller;

import com.example.vehiclerental.model.Complaint;
import com.example.vehiclerental.service.ComplaintService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/complaints")
public class ComplaintController {
    private final ComplaintService service;
    public ComplaintController(ComplaintService service){this.service=service;}

    @PostMapping("") public ResponseEntity<?> submit(@RequestBody Complaint c){ return ResponseEntity.ok(service.submit(c)); }
    @PutMapping("/{id}") public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Complaint c){ 
        if (service.find(id).isEmpty()) return ResponseEntity.notFound().build();
        c.setId(id);
        return ResponseEntity.ok(service.submit(c)); 
    }
    @GetMapping("") public List<Complaint> all(){ return service.all(); }
    @GetMapping("/user/{userId}") public List<Complaint> byUser(@PathVariable Long userId){ return service.findByUserId(userId); }
    @GetMapping("/booking/{bookingId}") public List<Complaint> byBooking(@PathVariable Long bookingId){ return service.findByBookingId(bookingId); }
    @PutMapping("/resolve/{id}") public ResponseEntity<?> resolve(@PathVariable Long id){
        var opt = service.find(id);
        if(opt.isEmpty()) return ResponseEntity.notFound().build();
        Complaint c = opt.get();
        c.setStatus("RESOLVED");
        return ResponseEntity.ok(service.submit(c));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        if (service.find(id).isEmpty()) return ResponseEntity.notFound().build();
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

}
