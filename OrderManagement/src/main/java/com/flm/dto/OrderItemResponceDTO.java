package com.flm.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderItemResponceDTO {

	private long orderItemId;
	
	//private OrderItemResponceDTO itemResponceDTO;
	
	private long itemId;
	
	private String itemName;
	
	private double orderItemPrice;
	
	private double orderItemQuantity;
	
	private int discount;
	
}
