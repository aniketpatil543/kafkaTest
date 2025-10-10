package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Order;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

	@GetMapping("/get/{id}")
	public Order getOrder(@PathVariable("id") Long id) {		
		return new Order(id, 100L, 250L, "Aniket");
	}
	
	@PostMapping("/create")
	public Order createOrder(@RequestBody Order order) {
		return order;
	}
	
	
}
