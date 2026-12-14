package com.flm.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.flm.dao.ItemRepository;
import com.flm.dao.OrderItemRepository;
import com.flm.dto.ItemRequestDTO;
import com.flm.dto.ItemResponseDTO;
import com.flm.dto.UpdateItemRequestDTO;
import com.flm.exception.ItemNotFoundExcetion;
import com.flm.model.Item;
import com.flm.service.ItemService;

@Service
public class ItemServiceImpl implements ItemService {
	
	private final OrderItemRepository orderItemRepository;
	@Autowired
	ItemRepository itemRepository;

	ItemServiceImpl(OrderItemRepository orderItemRepository) {
		this.orderItemRepository = orderItemRepository;
	}

	@Override
	public ItemResponseDTO saveItem(ItemRequestDTO itemRequestDTO) {
		
		Item item=new Item();
		item.setItemName(itemRequestDTO.getItemName());
		item.setCategory(itemRequestDTO.getCategory());
		item.setBrand(itemRequestDTO.getBrand());
		item.setPrice(itemRequestDTO.getPrice());
		item.setQuantity(itemRequestDTO.getQuantity());
		item.setDiscount(itemRequestDTO.getDiscount());
		item.setRating(0);
		
		Item savedItem= itemRepository.save(item);
		
		ItemResponseDTO itemResponseDto= new ItemResponseDTO();
		
		itemResponseDto.setItemId(savedItem.getItemId());
		itemResponseDto.setItemName(savedItem.getItemName());
		itemResponseDto.setBrand(savedItem.getBrand());
		itemResponseDto.setCategory(savedItem.getCategory());
		itemResponseDto.setDiscount(savedItem.getDiscount());
		itemResponseDto.setQuantity(savedItem.getQuantity());
		itemResponseDto.setPrice(savedItem.getPrice());
		itemResponseDto.setRating(savedItem.getRating());
		
		return itemResponseDto;
		
	}

	@Override
	public ItemResponseDTO getItem(long id) {
		Item item=itemRepository.findById(id)
				.orElseThrow(()->new ItemNotFoundExcetion("Item not found with id: "+id));
		
		ItemResponseDTO itemResponseDTO=new ItemResponseDTO();
		BeanUtils.copyProperties(item, itemResponseDTO);
		return itemResponseDTO;
	}

	@Override
	public List<ItemResponseDTO> getAllItems() {

		List<Item> itemList=itemRepository.findAll();
		
	List<ItemResponseDTO> items= new ArrayList<ItemResponseDTO>();
//		
//		for(Item item: itemList) {
//			ItemResponseDTO itemResponseDTO=new ItemResponseDTO();
//			BeanUtils.copyProperties(item, itemResponseDTO);
//			items.add(itemResponseDTO);
//		}
//		

//		   items=itemList.stream().map(item->{
//			 ItemResponseDTO dto = new ItemResponseDTO();
//             BeanUtils.copyProperties(item, dto);
//             return dto;
//		}).collect(Collectors.toList());
		
		itemList.forEach(item -> {
	        ItemResponseDTO dto = new ItemResponseDTO();
	        BeanUtils.copyProperties(item, dto);
	        items.add(dto);
	    });
		
		return items;
	}

	@Override
	public ItemResponseDTO updateItem(long id, UpdateItemRequestDTO itemRequestDTO) {
		
		Item item=itemRepository.findById(id).get();
		
		BeanUtils.copyProperties(itemRequestDTO, item);
		Item savedItem=itemRepository.save(item);
		
		ItemResponseDTO itemResponseDTO=new ItemResponseDTO();
		
		BeanUtils.copyProperties(savedItem, itemResponseDTO);
		return itemResponseDTO;
	}

	@Override
	public void deleteItemById(long id) {
		itemRepository.deleteById(id);
		
	}

	@Override
	public List<ItemResponseDTO> findByItemNameStartingWith(String itemName) {
		
		List<Item> itemList=itemRepository.findByItemNameStartingWith(itemName);
		
		List<ItemResponseDTO> items=new ArrayList<ItemResponseDTO>();
		for(Item item:itemList) {
			ItemResponseDTO itemResponseDTO=new ItemResponseDTO();
			BeanUtils.copyProperties(item, itemResponseDTO);
			items.add(itemResponseDTO);
		}
		
		return items;
	}

	@Override
	public List<ItemResponseDTO> getItemContainingName(String itemName) {
		List<Item> itemList= itemRepository.findByItemNameContaining(itemName);
		
		List<ItemResponseDTO> itemResponceDTOList= new ArrayList<ItemResponseDTO>();
		for(Item item:itemList ) {
			ItemResponseDTO itemResponseDTO = new ItemResponseDTO();
			BeanUtils.copyProperties(item, itemResponseDTO);
			itemResponceDTOList.add(itemResponseDTO);
			
		}
		return itemResponceDTOList;
	}

	@Override
	public ItemResponseDTO updateRating(long itemId, double rating) {
		itemRepository.updateRating(itemId, rating);
		ItemResponseDTO itemResponseDTO = getItem(itemId);
		return itemResponseDTO;
	}

}
