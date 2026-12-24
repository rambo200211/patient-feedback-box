package com.example.feedback.service;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.example.feedback.model.Feedback;
import com.example.feedback.repository.FeedbackRepository;

class FeedbackServiceTest {

    private FeedbackRepository repository;
    private FeedbackService service;

    @BeforeEach
    void setUp() {
        repository = mock(FeedbackRepository.class);
        service = new FeedbackService(repository);
    }

    @Test
    void addShouldSetCreatedAt() {

        Feedback feedback = new Feedback();

        feedback.setName("Kamal");
        feedback.setMessage("Good service");

        when(repository.save(feedback))
                .thenReturn(feedback);

        Feedback result = service.add(feedback);

        assertNotNull(result.getCreatedAt());

        verify(repository).save(feedback);
    }

    @Test
    void addShouldClearId() {

        Feedback feedback = new Feedback();

        feedback.setId("existing-id");
        feedback.setName("Kamal");
        feedback.setMessage("Good service");

        when(repository.save(feedback))
                .thenReturn(feedback);

        Feedback result = service.add(feedback);

        assertNull(result.getId());

        verify(repository).save(feedback);
    }

    @Test
    void getAllShouldReturnRepositoryData() {

        Feedback feedback = new Feedback();

        feedback.setName("Kamal");
        feedback.setMessage("Good service");

        List<Feedback> expected = List.of(feedback);

        when(repository.findAllByOrderByCreatedAtDesc())
                .thenReturn(expected);

        List<Feedback> result = service.getAll();

        assertEquals(expected, result);

        verify(repository)
                .findAllByOrderByCreatedAtDesc();
    }
}