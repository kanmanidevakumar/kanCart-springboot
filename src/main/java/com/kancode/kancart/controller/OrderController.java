package com.kancode.kancart.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kancode.kancart.dto.CreateOrderRequest;
import com.kancode.kancart.entity.Order;
import com.kancode.kancart.service.OrderService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
	@Autowired
	private OrderService orderService;
    
	
	
	@PostMapping("/api/orders")
	public ResponseEntity<?> createOrder(@RequestBody CreateOrderRequest orderRequest){
		
		
		
		Order order = orderService.createOrder(orderRequest);
		return ResponseEntity.ok().body(order);
	}

}
