package com.example.demo.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.example.demo.dto.Order;

import lombok.experimental.var;

@RestController
@RequestMapping("/api/employee")
public class EmployeeController {

	@Autowired
	private RestTemplate restTemplate;
	
	
	@PostMapping("/getOrder/{id}")
	public ResponseEntity<?> getOrder(@PathVariable("id") Long id){
		String urlString= "http://localhost:8081/api/orders/get/"+id;
		Map<Object, Object> response= restTemplate.getForObject(urlString, Map.class);
		return ResponseEntity.status(HttpStatus.OK).body(response);
	}
	
	@PostMapping("/createOrder")
	public ResponseEntity<?> createOrder(@RequestBody Order order){
		String urlString= "http://localhost:8081/api/orders/create";
		Map<Object, Object> response = restTemplate.postForObject(urlString, order, Map.class);
		return ResponseEntity.status(HttpStatus.OK).body(response);
	}
		
}
