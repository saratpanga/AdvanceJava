package com.flm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.flm.dto.OrderResponceDTO;
import com.flm.dto.OrderResquestDTO;
import com.flm.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {

	@Autowired
	OrderService orderService;
	
	@PostMapping("/new")
	public OrderResponceDTO placeOrder(@RequestBody OrderResquestDTO orederRequestDTO) {
		return orderService.placeOrder(orederRequestDTO);
	}
}
