package com.sathya.restapi.RestApiApplication.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sathya.restapi.RestApiApplication.Exception.EmployeeNotFoundException;

import com.sathya.restapi.RestApiApplication.Repository.EmployeeRepository;
import com.sathya.restapi.RestApiApplication.model.Employee;

@Service

public class EmployeeService {
	@Autowired
	EmployeeRepository employeeRepository;

	public Employee SaveEmployee(Employee employee) {
		
		//Department HR Developer Tester
		if(!employee.getDept().equalsIgnoreCase("Hr") && !employee.getDept().equalsIgnoreCase("Dev") && 
				!employee.getDept().equalsIgnoreCase("Tester"))
		{
			throw new RuntimeException("Dept is not here");
		}
		
		
		//Starting Letter is Captial
		String dept = employee.getDept();
		String formattedString = dept.substring(0, 1).toUpperCase()  
		                        + dept.substring(1).toLowerCase();  
		employee.setDept(formattedString);


		
		//Salary > 30K bonus 10%
		double bonus = 0;
		if (employee.getSalary() > 30000) {
		    bonus = employee.getSalary() * 0.10;  
		    employee.setSalary(employee.getSalary() + bonus); 
		}
		
		
		// Male or Female
		if(employee.getGender().equalsIgnoreCase("male") || employee.getGender().equalsIgnoreCase("female"))
		{
			employee.setGender(employee.getGender().substring(0,1).toUpperCase());
		}

		 
	
		
		
		Employee employees = employeeRepository.save(employee);
		return employees;
		
		
		
	}

	public List<Employee> getAllEmployees() {
		List<Employee> employees = employeeRepository.findAll();
		
		return employees;
		
		
		
	}
	
	public void deleteEmployeeByid(Long id) {
	    if(employeeRepository.existsById(id)) {
	        employeeRepository.deleteById(id);
	    } else {
	        throw new EmployeeNotFoundException("The data is not present");
	    }
	}


	public Employee updateEmployeeById(Long id, Employee updateEmployeeDetails) {
		
		//based on  id get existing value
          Optional<Employee> optionalEmployee = employeeRepository.findById(id);
          Employee existingemp = optionalEmployee.orElseThrow(() -> new EmployeeNotFoundException("Employee not found" + id));
          
        //update the existing employee with new update details  
          
          existingemp.setName(updateEmployeeDetails.getName());
          existingemp.setSalary(updateEmployeeDetails.getSalary());
          existingemp.setDept(updateEmployeeDetails.getDept());
          existingemp.setGender(updateEmployeeDetails.getGender());
          
          //save the updated data
         return employeeRepository.save(existingemp);
          
		
	}

	public Employee getId(Long id) {
		
		Optional<Employee> optionalEmp = employeeRepository.findById(id);
		 return optionalEmp.orElseThrow(() -> new EmployeeNotFoundException("the map with"+id+"not available"));
		 
		
	}

	public Employee updateEmpSpecificDetais(Long id, Map<String, Object> updateSpecificDetails) {
	Optional<Employee> optEmp	= employeeRepository.findById(id);
	Employee existingEmp = optEmp.orElseThrow(() -> new EmployeeNotFoundException("Emp not found"));
	
	updateSpecificDetails.forEach((k,v) -> { switch(k)
		{
			case "name" : existingEmp.setName((String) v);
			break;
			case "salary" : existingEmp.setSalary((Double) v);
			break;
			case "dept" : existingEmp.setDept((String) v);
			break;
			case "gender" : existingEmp.setGender((String) v);
			break;
			default : throw new IllegalArgumentException("Argument is illegal");
			
			
	
		}
	
		
	
	});
	
	return employeeRepository.save(existingEmp);
	
		
		
	}

	public List<Employee>  saveAllEmployees(List<Employee> employees) {
		
		List<Employee> saveEmployeeDetails = employeeRepository.saveAll(employees);
		
		return saveEmployeeDetails;

		
		
	
		
	}

	
	public Long getAllCount() {
		long count = employeeRepository.count();
		return count;
		
		
	}

	public void deleteAllEmp() {
		employeeRepository.deleteAll();
		
		
	}
	

}
