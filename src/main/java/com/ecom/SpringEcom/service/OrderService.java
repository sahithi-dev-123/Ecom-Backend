package com.ecom.SpringEcom.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecom.SpringEcom.model.Orders;
import com.ecom.SpringEcom.model.OrderEntity;
import com.ecom.SpringEcom.model.Product;
import com.ecom.SpringEcom.model.dto.OrderItemRequest;
import com.ecom.SpringEcom.model.dto.OrderItemResponse;
import com.ecom.SpringEcom.model.dto.OrderRequest;
import com.ecom.SpringEcom.model.dto.OrderResponse;
import com.ecom.SpringEcom.repo.OrderRepo;
import com.ecom.SpringEcom.repo.ProductRepo;

@Service
public class OrderService {
	
	@Autowired
	private ProductRepo productRepo;
	
	@Autowired
	private OrderRepo orderRepo;

	public OrderResponse placeOrder(OrderRequest orderRequest) {
		// TODO Auto-generated method stub
		
		Orders order = new Orders();
		
		String orderId = "ORD" + UUID.randomUUID().toString().substring(0,8).toUpperCase();
		
		order.setOrderId(orderId);
		order.setCustomerName(orderRequest.email());
		order.setStatus("PLACED");
		order.setOrderDate(LocalDate.now());
		
		List<OrderEntity> orderItems = new ArrayList<> ();
		for(OrderItemRequest itemReq: orderRequest.items()) {
			Product product = productRepo.findById(itemReq.productId())
					.orElseThrow(() -> new RuntimeException("Product not found"));
			product.setStockQuantity(product.getStockQuantity() - itemReq.quantity());
			productRepo.save(product);
			
			OrderEntity orderItem = new OrderEntity(product,itemReq.quantity(),product.getPrice().multiply(BigDecimal.valueOf(itemReq.quantity()))
					,order);
			orderItems.add(orderItem);
		}
		order.setOrderItems(orderItems);
		Orders savedOrder = orderRepo.save(order);
		
		List<OrderItemResponse> itemResponses = new ArrayList<> ();
		
		for(OrderEntity item: order.getOrderItems()) {
			OrderItemResponse orderItemResponse = new OrderItemResponse(
					item.getProduct().getName(),
					item.getQuanity(),
					item.getTotalPrice()
			);
			itemResponses.add(orderItemResponse);
		}
		
		OrderResponse orderResponse = new OrderResponse(savedOrder.getOrderId(), savedOrder.getCustomerName(),
				savedOrder.getEmail(),
			    savedOrder.getStatus(),
			    savedOrder.getOrderDate(),
			    itemResponses
				);
		
		return orderResponse;
	}

	public List<OrderResponse> getAllOrderResponses() {
		// TODO Auto-generated method stub
		
		List<Orders> orders = orderRepo.findAll();
		List<OrderResponse> orderResponses = new ArrayList<>();
		
		
		
		for(Orders order: orders) {
			
			List<OrderItemResponse> itemResponses= new ArrayList<> ();
			
			for(OrderEntity item: order.getOrderItems()) {
				OrderItemResponse orderItemResponse= new OrderItemResponse(
						item.getProduct().getName(),
						item.getQuanity(),
						item.getTotalPrice()
						);
				itemResponses.add(orderItemResponse);
			}
			
			OrderResponse orderResponse = new OrderResponse(
					order.getOrderId(),
					order.getCustomerName(),
					order.getEmail(),
					order.getStatus(),
					order.getOrderDate(),
					itemResponses
					);
			orderResponses.add(orderResponse);
		}
		
		return orderResponses;
	}

}
