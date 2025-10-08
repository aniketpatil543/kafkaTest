package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.FeebackDTO;
import com.fasterxml.jackson.databind.ObjectMapper;

@RestController
@RequestMapping("/api/feedback")
public class FeedbackController {

	
	@Autowired
	private KafkaTemplate<String, String>kafkaTemplate;
	
	@Value("${topic.Feedback}")
	private String topicName;
	
	@PostMapping("/create")
	public ResponseEntity<?> createFeedback(@RequestBody FeebackDTO feebackDTO ){
		try {
			
			ObjectMapper objectMapper=new ObjectMapper();
			String message = objectMapper.writeValueAsString(feebackDTO);

			kafkaTemplate.send(topicName,message);
			
			return ResponseEntity.ok("Feedback sent successfully!");
		} catch (Exception e) {
			// TODO: handle exception
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to send feedback: " + e.getMessage());
		}
	}
	
}
