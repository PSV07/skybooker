package com.skybooker.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<String> 
	handleNotFound(ResourceNotFoundException ex)
	{
		return ResponseEntity
				.status(HttpStatus.NOT_FOUND)
				.body(ex.getMessage());
				
	}
	
	@ExceptionHandler(BusinessException.class)
	public ResponseEntity<String>
		handleInvalidRequest(BusinessException ex){
		
		return ResponseEntity
				.status(HttpStatus.BAD_REQUEST)
				.body(ex.getMessage());
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<String>
		handleValidationException(MethodArgumentNotValidException ex)
		{
		
		String errormessage = ex.getBindingResult()
				.getFieldError()
				.getDefaultMessage();
		
		return ResponseEntity
				.badRequest()
				.body(errormessage);
		}
}
