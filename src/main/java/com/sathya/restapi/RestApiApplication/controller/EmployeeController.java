package com.sathya.restapi.RestApiApplication.controller;


import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sathya.restapi.RestApiApplication.model.Employee;
import com.sathya.restapi.RestApiApplication.service.EmployeeService;

import jakarta.validation.Valid;

@RequestMapping("/api/employee")
@RestController

public class EmployeeController {

	@Autowired
	EmployeeService employeeService;
	
	
	@PostMapping("/save")
	public ResponseEntity<Employee> saveEmployee(@RequestBody @	Valid Employee employee) {
		Employee employees = employeeService.SaveEmployee(employee);
		
		return ResponseEntity.status(HttpStatus.CREATED)
				.header("info", "data added Successfully")
				.body(employees);
		
		
		
		
		
		
		
	}

	
	
	@GetMapping("/getall")
	public ResponseEntity<List<Employee>> getEmployees( ) {
		List<Employee> employees = employeeService.getAllEmployees();
		
		return ResponseEntity.status(HttpStatus.OK)
				.header("info", "data retervied Successfully")
				.body(employees);
		
		
		
		
		
		
		
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Employee> getEmployeeById(@PathVariable("id") Long id){
		
		Employee employee = employeeService.getId(id);
		return ResponseEntity.ok(employee);
		
		
	}

	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteById(@PathVariable("id") long id){
		return ResponseEntity.noContent().build();
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Employee> updatedEmployee(@PathVariable("id") Long id, @RequestBody Employee updateEmployeeDetails){
	Employee employee	= employeeService.updateEmployeeById(id, updateEmployeeDetails);
		return ResponseEntity.status(HttpStatus.OK)
				.header("info", "data update successfully")
				.body(employee);
		
	}
	
	@PatchMapping("/{id}")
	public ResponseEntity<Employee> updateEmpDetails(@PathVariable("id") Long id,@RequestBody Map<String, Object> updateSpecificDetails ){
		Employee employee = employeeService.updateEmpSpecificDetais(id, updateSpecificDetails);
		return ResponseEntity.status(HttpStatus.OK)  
				.header("info", "data partailupdated")
				.body(employee);
	}
	
	//Save all Employee Details
	@PostMapping("/bulk")
	public ResponseEntity<List<Employee>> saveAllEmp(@RequestBody List<Employee> employees){
	List<Employee>	saveAllEmployeeDetails = employeeService.saveAllEmployees(employees);
	
	return ResponseEntity.status(HttpStatus.CREATED)
			.header("info", "datal all updated Successfully")
			.body(saveAllEmployeeDetails );
	}
	
	@GetMapping("/count")
	public ResponseEntity<Long> getCountEmployees(){
	  Long employeesCount = employeeService.getAllCount();
		return ResponseEntity.status(HttpStatus.OK)
				.header("info", "data all reterive successfully")
				.body(employeesCount);
		
		
		
	}
	
	
	@DeleteMapping("/deletall")
	public ResponseEntity<Void> deleteAllDetails(){
		employeeService.deleteAllEmp();
		return ResponseEntity.status(HttpStatus.NO_CONTENT)
				.header("info", "date delete successfully")
				.build();
		
	}
	
	
	
	
}
