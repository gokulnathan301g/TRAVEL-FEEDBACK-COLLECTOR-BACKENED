package com.travel.feedback.controller;

import com.travel.feedback.entity.Feedback;
import com.travel.feedback.service.FeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/feedback")
@CrossOrigin(origins = "*") // For development purposes
public class FeedbackController {

    @Autowired
    private FeedbackService feedbackService;

    @PostMapping
    public ResponseEntity<Feedback> addFeedback(@RequestBody Feedback feedback) {
        try {
            Feedback savedFeedback = feedbackService.addFeedback(feedback);
            return new ResponseEntity<>(savedFeedback, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping
    public ResponseEntity<List<Feedback>> getAllFeedback() {
        return new ResponseEntity<>(feedbackService.getAllFeedback(), HttpStatus.OK);
    }

    @GetMapping("/search")
    public ResponseEntity<List<Feedback>> searchFeedback(
            @RequestParam(required = false) String busNumber,
            @RequestParam(required = false) String busName,
            @RequestParam(required = false) String fromPlace,
            @RequestParam(required = false) String toPlace) {
        
        List<Feedback> results = feedbackService.searchFeedback(busNumber, busName, fromPlace, toPlace);
        return new ResponseEntity<>(results, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteFeedback(@PathVariable String id) {
        boolean deleted = feedbackService.deleteFeedback(id);
        if (deleted) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    @GetMapping("/count")
    public ResponseEntity<Long> getFeedbackCount() {
        return new ResponseEntity<>(feedbackService.countFeedback(), HttpStatus.OK);
    }
}
