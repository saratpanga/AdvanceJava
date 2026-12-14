package com.flm.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(ItemNotFoundExcetion.class)
	public ResponseEntity<String> handleItemNotFoundException(ItemNotFoundExcetion itemNotFoundExcetion){
		return new ResponseEntity<String>(itemNotFoundExcetion.getMessage(), HttpStatus.NOT_FOUND);
		
	}
}

