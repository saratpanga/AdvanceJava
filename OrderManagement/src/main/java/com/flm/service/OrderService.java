package com.flm.service;

import com.flm.dto.OrderResponceDTO;
import com.flm.dto.OrderResquestDTO;

public interface OrderService {
	
	public OrderResponceDTO placeOrder(OrderResquestDTO orderResquestDTO);

}
