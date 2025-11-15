package com.kancode.kancart.service;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kancode.kancart.dto.CreateOrderRequest;
import com.kancode.kancart.dto.OrderItemDto;
import com.kancode.kancart.entity.Order;
import com.kancode.kancart.entity.OrderItem;
import com.kancode.kancart.entity.Product;
import com.kancode.kancart.repository.OrderRepository;
import com.kancode.kancart.repository.ProductRepository;

@Service
public class OrderService {
	
	
	@Autowired
	private ProductRepository prodRepo;
	
	@Autowired
	private OrderRepository orderRepo;
	
	public Order createOrder(CreateOrderRequest orderRequest) {
		Order order = new Order();
		order.setStatus("PENDING");
		double totalItemsAmount = 0;
		
		for(OrderItemDto item: orderRequest.getOrderItems()) {
			
			OrderItem orderItem = new OrderItem();
			orderItem.setName(item.getName());
			orderItem.setPrice(item.getPrice());
			orderItem.setImage(item.getImage());
			orderItem.setQuantity(item.getQuantity());
			
			
			
			Product product =prodRepo.findById(item.getProductId()).orElseThrow(() -> new RuntimeException("Product Not Found"));
			orderItem.setProduct(product);
			
			
			totalItemsAmount += item.getPrice()*item.getQuantity();
			
			
			order.getOrderItems().add(orderItem);
			
		}
		order.setTotalItemsAmount(totalItemsAmount);
		double totalAmount =0;
		double taxAmount = 10;
		totalAmount = totalItemsAmount+ taxAmount;
		order.setTotalAmount(totalAmount);
		order.setTaxAmount(taxAmount);
		order.setOrderNo(UUID.randomUUID().toString());
		return orderRepo.save(order);
	}


}
