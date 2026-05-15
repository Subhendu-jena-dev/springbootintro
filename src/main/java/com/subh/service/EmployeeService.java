package com.subh.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;
import com.subh.aop.EmployeeServiceAspect;
import com.subh.entity.Employee;
import com.subh.repository.EmployeeRepository;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;

@Component
@Slf4j
public class EmployeeService {

//    private final EmployeeServiceAspect employeeServiceAspect;

	@Autowired
	private EmployeeRepository empro;


//	private static final Logger log=LoggerFactory.getLogger(EmployeeService.class);

	@Transactional // auto matic execute commit and rollback
	public String saveEmployeeService(Employee employee) {
		System.out.println(empro.getClass().getName());
		Employee emp = empro.save(employee);
		return "employee saved with id: " + emp.getId();

	}

	
	public String getSingleEmployeeService(Integer id) {
		Optional<Employee> opt = empro.findById(id);
		if (opt.isPresent()) {
			return "Employee, name:" + opt.get().getName() + "address: " + opt.get().getAddress();
		}
		return "Employee does not found with id: " + id;
	}

	
	@Transactional
	public String updateEmployeeService(Employee employee) {
		boolean isPresent = empro.existsById(employee.getId());
		if (!isPresent) {
			return "Employee not found with id " + employee.getId();
		}
		empro.save(employee);
		return "Employee updated with new data";
	}

	public String deleteEmployeeService(Integer id) {
		boolean isPresent = empro.existsById(id);
		if (!isPresent)
			return "Employee not found with id " + id;
		empro.deleteById(id);
		return "Employee deleted with id " + id;
	}
	

	@Transactional
	public String saveAllEmployee(List<Employee> employees) {
		empro.saveAll(employees);
		return "All employees saved";
	}

	public String getNoOfEmployeesService() {
		try {
			long numberOfEmployee = empro.count();

//	    	log.info("Number ofemployee data fatched");
//	    	log.trace("no of employe data fetched");

			return "Total number of employee is : " + numberOfEmployee;

		} catch (Exception e) {
//			log.error("cant fetch no of employee data "+e.getMessage());

			return "No data fetched";
		}
//	    finally {
//	    	throw new ArithmeticException();
//	    }
		// finally written to check@Afterthrowing

	}

	public List<String> getAllEmployee() {
//    	List<Employee> employees =empro.findAll();
//    	List<String> studentStrings=new ArrayList<String>() ;
//    	for(Employee emp:employees) studentStrings.add(emp.toString());

		List<String> empdetail = empro.findAll().stream().map(s -> s.toString()).toList();

		return empdetail;
	}

//	first page no starts from 0
	public List<String> getAllEmployeePage(int pageno, int pagesize) {
		// Pageable pageable=PageRequest.of(pageno, pagesize);
		// if we want sorted result
		Pageable pageable = PageRequest.of(pageno, pagesize, Sort.by("id").descending());

		Page<Employee> page = empro.findAll(pageable);
		List<Employee> employees = page.getContent();
		return employees.stream().map(i -> i.toString()).toList();

	}
	
	
	public String getEmployeeDetailsByName(String name) {
		Optional<Employee> optionalemployee=empro.getByName(name);
		if (optionalemployee.isPresent()) {
			return optionalemployee.get().toString();
		}
		else {
			throw new RuntimeException("invalid name");
		}
	}
	
	
	public List<String> getEmployeesGreaterSalaryThan(Double salary){
		List<Employee> employees=empro.findEmployeeSalaryMoreThan(salary);
		return employees.stream().map(i->i.toString()).toList();
	}
	
	public List<String> getallEmployyebyUserDefinedQuery(){
		List<Employee> employees=empro.getAllEmployee();
		return employees.stream().map(i->i.toString()).toList();
	}
	
	
	
	
	

}
