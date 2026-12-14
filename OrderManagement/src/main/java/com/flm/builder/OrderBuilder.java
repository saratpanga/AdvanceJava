package com.flm.builder;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.flm.dto.OrderItemRequestDTO;
import com.flm.dto.OrderItemResponceDTO;
import com.flm.dto.OrderResponceDTO;
import com.flm.dto.OrderResquestDTO;
import com.flm.dto.OrderStatus;
import com.flm.model.Order;
import com.flm.model.OrderItem;

public class OrderBuilder {

	public static Order buildOrderFromOrderRequestDTO(OrderResquestDTO orderResquestDTO) {
		 
		List<OrderItemRequestDTO> orderItemsRequestDTOs=orderResquestDTO.getOrderItemRequestDTO();
		
		List<OrderItem> orderItemList=new ArrayList<OrderItem>();
		
		for(OrderItemRequestDTO orderItemRequestDTO:orderItemsRequestDTOs) {
			
			OrderItem orderItem = OrderItemBuilder.buildOrederItemFromOrderItemRequestDTO(orderItemRequestDTO);
			orderItemList.add(orderItem);
		}
		
		return Order.builder()
			.name(orderResquestDTO.getName())
			.numberOfItems(orderResquestDTO.getNumberOfItems())
			.totalPrice(orderResquestDTO.getTotalPrice())
			.dateOfOrder(LocalDate.now())
			.orderStatus(OrderStatus.PLACED)
			.orderItems(orderItemList)
			.build();
		
	}
	
	public static OrderResponceDTO buildOrderResonceDTOFromOrder(Order order) {
		
		List<OrderItem> orderItems = order.getOrderItems();
		
		List<OrderItemResponceDTO> oderItemResponceDTOsList=new ArrayList<OrderItemResponceDTO>();
		
		for(OrderItem orderItem:orderItems) {
			
			OrderItemResponceDTO orderItemResonceDTO = OrderItemBuilder.buildOrderItemResonceDTOFromOrderItem(orderItem);
			oderItemResponceDTOsList.add(orderItemResonceDTO);
		}
		
		return   OrderResponceDTO.builder()
				.orderId(order.getOrderId())
				.numberOfItems(order.getNumberOfItems())
				.totalPrice(order.getTotalPrice())
				.dateOfOrder(order.getDateOfOrder())
				.orderStatus(order.getOrderStatus())
				.name(order.getName())
				.orderItemResponceDTO(oderItemResponceDTOsList)
				.build();
	}
}
