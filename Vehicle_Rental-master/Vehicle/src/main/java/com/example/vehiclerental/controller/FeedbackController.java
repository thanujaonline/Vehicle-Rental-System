package com.example.vehiclerental.controller;

import com.example.vehiclerental.model.Feedback;
import com.example.vehiclerental.repository.FeedbackRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/feedback")
@CrossOrigin(origins = "*")
public class FeedbackController {

    private final FeedbackRepository repo;

    public FeedbackController(FeedbackRepository repo) {
        this.repo = repo;
    }

    // Add new feedback
    @PostMapping("/")
    public ResponseEntity<Feedback> add(@RequestBody Feedback f) {
        return ResponseEntity.ok(repo.save(f));
    }

    // Get all feedbacks for a vehicle
    @GetMapping("/vehicle/{vehicleId}")
    public ResponseEntity<List<Feedback>> getByVehicle(@PathVariable Long vehicleId) {
        List<Feedback> list = repo.findByVehicleId(vehicleId);
        return ResponseEntity.ok(list);
    }

    // Get all feedbacks by a user
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Feedback>> getByUser(@PathVariable Long userId) {
        List<Feedback> list = repo.findByUserId(userId);
        return ResponseEntity.ok(list);
    }

    // Get average rating for a vehicle
    @GetMapping("/vehicle/{vehicleId}/average")
    public ResponseEntity<java.util.Map<String, Object>> getAverageRating(@PathVariable Long vehicleId) {
        List<Feedback> feedbacks = repo.findByVehicleId(vehicleId);
        java.util.Map<String, Object> result = new java.util.HashMap<>();
        
        if (feedbacks.isEmpty()) {
            result.put("average", 0.0);
            result.put("count", 0);
        } else {
            double average = feedbacks.stream()
                    .mapToInt(Feedback::getRating)
                    .average()
                    .orElse(0.0);
            result.put("average", average);
            result.put("count", feedbacks.size());
        }
        
        return ResponseEntity.ok(result);
    }

    // Update feedback by ID
    @PutMapping("/{id}")
    public ResponseEntity<Feedback> update(@PathVariable Long id, @RequestBody Feedback f) {
        Optional<Feedback> existing = repo.findById(id);
        if (existing.isEmpty()) return ResponseEntity.notFound().build();

        Feedback fb = existing.get();
        fb.setRating(f.getRating());
        fb.setComment(f.getComment());
        return ResponseEntity.ok(repo.save(fb));
    }

    // Delete feedback by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
