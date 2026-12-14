package com.flm.builder;

import com.flm.dto.OrderItemRequestDTO;
import com.flm.dto.OrderItemResponceDTO;
import com.flm.model.OrderItem;

public class OrderItemBuilder {

	public static OrderItem buildOrederItemFromOrderItemRequestDTO(OrderItemRequestDTO orderItemRequestDTO) {
			
		return OrderItem.builder()
			.orderItemPrice(orderItemRequestDTO.getOrderItemPrice())
			.orderItemQuantity(orderItemRequestDTO.getOrderItemQuantity())
			.discount(orderItemRequestDTO.getDiscount())
			.build();
	}
	
	public static OrderItemResponceDTO buildOrderItemResonceDTOFromOrderItem(OrderItem orderItem) {
		
		return OrderItemResponceDTO.builder()
			.orderItemId(orderItem.getOrderItemId())
			.itemId(orderItem.getItem().getItemId())
			.discount(orderItem.getDiscount())
			.orderItemPrice(orderItem.getOrderItemPrice())
			.orderItemQuantity(orderItem.getOrderItemQuantity())
			.orderItemId(orderItem.getItem().getItemId())
			.itemName(orderItem.getItem().getItemName())
			.build();
	}
}
