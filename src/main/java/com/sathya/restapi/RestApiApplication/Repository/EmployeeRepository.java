package com.sathya.restapi.RestApiApplication.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sathya.restapi.RestApiApplication.model.Employee;
@Repository

public interaface EmployeeRepository extends JpaRepository<Employee,Long>{


	

}

