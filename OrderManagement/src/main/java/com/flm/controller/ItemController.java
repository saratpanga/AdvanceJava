package com.flm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.flm.dto.ItemRequestDTO;
import com.flm.dto.ItemResponseDTO;
import com.flm.dto.UpdateItemRequestDTO;
import com.flm.service.ItemService;

@RestController
@RequestMapping("/items")
public class ItemController {
	
	@Autowired
	ItemService itemService;
	
	@PostMapping("/add")
	public ResponseEntity<ItemResponseDTO> saveItem(@RequestBody ItemRequestDTO item) {
		ItemResponseDTO itemResponseDTO = itemService.saveItem(item);
		
		return new ResponseEntity<>(itemResponseDTO, HttpStatus.CREATED);
	}
	
	@GetMapping("/{id}")
	public ItemResponseDTO getItemById(@PathVariable long id) {
		return itemService.getItem(id);
		
	}
	@GetMapping
	public ResponseEntity<List<ItemResponseDTO>> getAllItem(){
		 List<ItemResponseDTO> allItems = itemService.getAllItems();
		 
		 return ResponseEntity.ok(allItems);
	}

	@PutMapping("/update/{id}")
	public ItemResponseDTO updateItem(@PathVariable long id, @RequestBody UpdateItemRequestDTO itemRequestDTO) {
		return itemService.updateItem(id,itemRequestDTO);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Void> deleteItemById(@PathVariable long id) {
		
		itemService.deleteItemById(id);
		
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}
	
	
	/* 
	 * **One way
	 * 
	 * // http://localhost:8000/items/starts-with?name=electric
	 * 
	 * @GetMapping("/starts-with") public List<ItemResponseDTO>
	 * getItemStartWith(@RequestParam String itemName){ return
	 * itemService.getItemStartWith(itemName); }
	 */
	
	@GetMapping("/starts-with/{name}")
	public List<ItemResponseDTO> getItemByName(@PathVariable String itemName){
		return itemService.findByItemNameStartingWith(itemName);
	}
	
	@GetMapping("/contains")
	public List<ItemResponseDTO> getItemContainingName(@RequestParam String itemName){
		return itemService.getItemContainingName(itemName);
		
	}
	
	// http://localhost:8000/items/rating?itemId=1&rating=4.6
	@GetMapping("/rating")
	public ResponseEntity<ItemResponseDTO> updateRating(@RequestParam(name="itemId") long itemId, @RequestParam(name="rating") double rating){
		 ItemResponseDTO itemResponseDTO = itemService.updateRating(itemId, rating);
		 return new ResponseEntity<>(itemResponseDTO,HttpStatus.OK);
	}
}
