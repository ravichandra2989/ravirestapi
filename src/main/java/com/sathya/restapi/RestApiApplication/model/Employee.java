package com.sathya.restapi.RestApiApplication.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Employee {
	
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Id
	private Long id;
	 @NotBlank(message = "Name cannot be empty")
	 @Size(min = 2, max = 50, message = "Name must be between 2–50 characters")
	private String name;
	 
	 
	 @NotNull(message = "Salary is required")
	 @Positive(message = "Salary must be a positive number")
	private double salary;
	 
	 	@NotBlank(message = "Department is required")
	  @Size(min = 2, max = 30, message = "Department must be between 2–30 characters")
	 	private String dept;
	 
	 
	 @NotBlank(message = "Gender is required")
	 @Pattern(regexp = "^(Male|Female|Other)$", message = "Gender must be Male, Female, or Other")
	 private String gender;
	
	

	  
	

}

