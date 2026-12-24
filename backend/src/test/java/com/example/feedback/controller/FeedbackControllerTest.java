package com.example.feedback.controller;

import com.example.feedback.model.Feedback;
import com.example.feedback.service.FeedbackService;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.http.MediaType;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(FeedbackController.class)
class FeedbackControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private FeedbackService service;

    @Test
    void getAllShouldReturnFeedbackList() throws Exception {

        Feedback feedback = new Feedback();
        feedback.setId("1");
        feedback.setName("Kamal");
        feedback.setMessage("Good service");

        when(service.getAll())
                .thenReturn(List.of(feedback));

        mockMvc.perform(get("/api/feedback"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Kamal"))
                .andExpect(jsonPath("$[0].message")
                        .value("Good service"));

        verify(service).getAll();
    }

    @Test
    void addShouldReturnCreated() throws Exception {

        Feedback feedback = new Feedback();
        feedback.setId("1");
        feedback.setName("Kamal");
        feedback.setMessage("Good service");

        when(service.add(any(Feedback.class)))
                .thenReturn(feedback);

        mockMvc.perform(post("/api/feedback")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                            "name": "Kamal",
                            "message": "Good service"
                        }
                        """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value("1"))
                .andExpect(jsonPath("$.name").value("Kamal"));

        verify(service).add(any(Feedback.class));
    }

    @Test
    void addShouldRejectBlankName() throws Exception {

        mockMvc.perform(post("/api/feedback")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                            "name": "",
                            "message": "Good service"
                        }
                        """))
                .andExpect(status().isBadRequest());

        verify(service, never()).add(any(Feedback.class));
    }
}