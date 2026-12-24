package com.example.feedback.service;

import java.time.Instant;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.feedback.model.Feedback;
import com.example.feedback.repository.FeedbackRepository;

@Service
public class FeedbackService {

    private final FeedbackRepository repository;

    public FeedbackService(FeedbackRepository repository) {
        this.repository = repository;
    }

    public List<Feedback> getAll() {
        return repository.findAllByOrderByCreatedAtDesc();
    }

    public Feedback add(Feedback feedback) {
        feedback.setId(null);
        feedback.setCreatedAt(Instant.now());

        return repository.save(feedback);
    }
}
