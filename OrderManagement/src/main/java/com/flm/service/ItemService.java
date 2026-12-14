package com.flm.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.flm.dto.ItemRequestDTO;
import com.flm.dto.ItemResponseDTO;
import com.flm.dto.UpdateItemRequestDTO;

public interface ItemService {

	public ItemResponseDTO saveItem(ItemRequestDTO item);
	
	public ItemResponseDTO getItem(long id);
	
	public List<ItemResponseDTO> getAllItems();
	
	public ItemResponseDTO updateItem(long id, UpdateItemRequestDTO item);

	public void deleteItemById(long id);

	public List<ItemResponseDTO> findByItemNameStartingWith(String itemName);

	public List<ItemResponseDTO> getItemContainingName(String itemName);

	public ItemResponseDTO updateRating(long itemId, double rating);

	
}
