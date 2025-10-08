package com.example.demo.service;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.example.demo.dto.FeebackDTO;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class FeedbackService {
    private List<FeebackDTO> feedbacks = new CopyOnWriteArrayList<>();
    private ObjectMapper objectMapper = new ObjectMapper();

    @KafkaListener(topics = "${topic.Feedback}", groupId = "AnalyticsGRP")
    public void consumeFeedback(String feedbackMessage) {
        try {
            FeebackDTO feedback = objectMapper.readValue(feedbackMessage, FeebackDTO.class);
            System.out.println("Feedback received: " + feedback);

            feedbacks.add(feedback);
        } catch (Exception e) {
            System.err.println("Failed to parse feedback: " + e.getMessage());
        }
    }

    public List<FeebackDTO> getFeedbacks() {
        return feedbacks;
    }
}
