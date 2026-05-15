package com.subh.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import com.subh.entity.Employee;



@Repository    //when a interface working with data base annotaion @Repository is used
//                                           <Entity class name,typeof primery key> 
public interface EmployeeRepository extends JpaRepository<Employee, Integer>{
	
	Optional<Employee>  getByName(String name);
	Optional<Employee>  getBySalaryIsGreaterThanEqual(Double salary);
	
	
	//jpa query
	@Query("select e from Employee e where e.salary> :salary")
	List <Employee> findEmployeeSalaryMoreThan( @Param("salary") Double salary);
	
	//db specific query
	@Query(value = "select * from employee",nativeQuery = true)
	List<Employee> getAllEmployee();
	
	
}



