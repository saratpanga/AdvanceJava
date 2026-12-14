package com.flm.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import com.flm.model.Item;



public interface ItemRepository extends JpaRepository<Item, Long>{

	List<Item> findByItemNameStartingWith(String itemName);

	List<Item> findByItemNameContaining(String itemName);

	@Query("update Item set rating =:rating where itemId = :itemId")
	@Modifying
	@Transactional
	public int updateRating(long itemId,double rating);

}
