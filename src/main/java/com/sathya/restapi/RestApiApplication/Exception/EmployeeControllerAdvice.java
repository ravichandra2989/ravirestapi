package com.sathya.restapi.RestApiApplication.Exception;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.sathya.restapi.RestApiApplication.model.ApiErrorResponse;


@RestControllerAdvice
public class EmployeeControllerAdvice {
	@ExceptionHandler(EmployeeNotFoundException.class) 
	public ResponseEntity<ApiErrorResponse> handleNotFound(EmployeeNotFoundException ex){
		ApiErrorResponse apiErrorResponse = new ApiErrorResponse();	
		apiErrorResponse.setStatusCode(HttpStatus.NOT_FOUND.value());
		apiErrorResponse.setDateTime(LocalDateTime.now());
		apiErrorResponse.setMessage(ex.getMessage());
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
				.header("error info", "employee not found")
				.body(apiErrorResponse);
		
		}
	
	

	

	@ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity <Map<String, String>> handLeValidationExceptions (MethodArgumentNotValidException ex) {
    	Map<String, String> errors = new  HashMap<>();
    	 ex.getBindingResult() 
    	 .getFieldErrors()
    	 .forEach(error -> {
    		  String fieldName = ((FieldError) error).getField();
    		  String message = error.getDefaultMessage(); errors.put(fieldName, message);
    				  
    	 }
    				  );
    		  
    	 
    	 return ResponseEntity.status (HttpStatus. BAD_REQUEST)
    			 .header("error info", "vaidations are fail") 
    			 .body(errors);
    	 

    	

    }
	
		
		
}

