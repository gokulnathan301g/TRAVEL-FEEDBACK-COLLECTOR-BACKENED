package com.travel.feedback.service;

import com.travel.feedback.entity.Feedback;
import com.travel.feedback.repository.FeedbackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FeedbackService {

    @Autowired
    private FeedbackRepository feedbackRepository;

    public Feedback addFeedback(Feedback feedback) throws Exception {
        feedback.setDate(java.time.LocalDateTime.now().toString());
        return feedbackRepository.save(feedback);
    }

    public List<Feedback> getAllFeedback() {
        return feedbackRepository.findAll();
    }

    public List<Feedback> searchFeedback(String busNumber, String busName, String fromPlace, String toPlace) {
        return feedbackRepository.searchFeedback(busNumber, busName, fromPlace, toPlace);
    }

    public boolean deleteFeedback(String id) {
        Optional<Feedback> feedback = feedbackRepository.findById(id);
        if (feedback.isPresent()) {
            feedbackRepository.deleteById(id);
            return true;
        }
        return false;
    }
    
    public long countFeedback() {
        return feedbackRepository.count();
    }
}
