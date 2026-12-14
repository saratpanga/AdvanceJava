package com.flm.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.flm.builder.OrderBuilder;
import com.flm.dao.ItemRepository;
import com.flm.dao.OrderRepository;
import com.flm.dto.OrderItemRequestDTO;
import com.flm.dto.OrderResponceDTO;
import com.flm.dto.OrderResquestDTO;
import com.flm.model.Item;
import com.flm.model.Order;
import com.flm.model.OrderItem;
import com.flm.service.OrderService;

@Service
public class OrderSeviceImpl implements OrderService {

	@Autowired
	OrderRepository orderRepository;
	
	@Autowired
	ItemRepository itemRepository;
	@Override
	public OrderResponceDTO placeOrder(OrderResquestDTO orderResquestDTO) {
		
		Order order = OrderBuilder.buildOrderFromOrderRequestDTO(orderResquestDTO);
		
		List<OrderItemRequestDTO> orderItemRequestDTOs = orderResquestDTO.getOrderItemRequestDTO();
		
		List<OrderItem> orderItems = order.getOrderItems();
		
		for(int i=0;i<orderItemRequestDTOs.size();i++) {
			long itemId = orderItemRequestDTOs.get(i).getItemId();
			Item item = itemRepository.findById(itemId).get();
			
			OrderItem orderItem = orderItems.get(i);
			
			orderItem.setItem(item);
			orderItem.setOrder(order);
		}
		
		Order saveOrder = orderRepository.save(order);
		
		return OrderBuilder.buildOrderResonceDTOFromOrder(saveOrder);
	}

	
}
