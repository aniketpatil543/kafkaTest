package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.FeebackDTO;
import com.example.demo.service.FeedbackService;

@RestController
@RequestMapping("/api/analytics")
public class AnalyticsController {

	
	
	@Autowired
	private FeedbackService feedbackService;
	
	
	@GetMapping("/getAll")
	public ResponseEntity<?> getAllFeedbacks(){
		List<FeebackDTO> feedsbackStrings=feedbackService.getFeedbacks();
		
		return ResponseEntity.ok().body(feedsbackStrings);
		
	
	}
}
