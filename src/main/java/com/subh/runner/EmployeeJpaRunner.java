package com.subh.runner;


import java.util.List;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.subh.entity.Employee;
import com.subh.repository.EmployeeRepository;
import com.subh.service.EmployeeService;

@Component
public class EmployeeJpaRunner implements CommandLineRunner {

	@Autowired
	private EmployeeService empService;
	@Override
	public void run(String... args) throws Exception {
		System.out.println(empService.getClass().getName());
		
		
		//save employyee
//	   Employee emp=new Employee("Priti","bbsr",751012,77000.9) ;
//	   String saveEmployeeResponse=empService.saveEmployeeService(emp);
//	   System.out.println(saveEmployeeResponse);
//		
		
		
		//find employee
//		String findempresponse=empService.getSingleEmployeeService(2);
//		System.out.println(findempresponse);
//	
		
		
		//update employee	
//		Employee employee=new Employee(2,"pritiranjan","Kalpana ,bbsr",751012,80000.80);
//		String updateResponse=empService.updateEmployeeService(employee);
//		System.out.println(updateResponse);
	
		
		
		//deelete Employee
//		String deleteResponse=empService.deleteEmployeeService(2);
//		System.out.println(deleteResponse);
//		
		
		
		
		//batch processeing or save all
//		Random random=new Random();
//		List<Employee> employees=List.of(
//				new Employee("Rati","Bhadrak",random.nextInt(1000000),random.nextDouble()),
//				new Employee("Smruti","Balasore",random.nextInt(1000000),random.nextDouble()),
//				new Employee("Bubu","Kendrapara",random.nextInt(1000000),random.nextDouble()),
//				new Employee("Ranjan","cuttack",random.nextInt(1000000),random.nextDouble())
//				
//				);
//		String saveResponse= empService.saveAllEmployee(employees);
//		System.out.println(saveResponse);
//		
		
		
		//finding count of all employees
//		String countResponse=empService.getNoOfEmployeesService();
//		System.out.println(countResponse);
		
		
		
		//findind all details of employees
//	List<String> empStrings=empService.getAllEmployee();
//	empStrings.forEach(System.out::println);
		
		
//		finding all deatailes of employee using paging
//   	List<String> empStrings=empService.getAllEmployeePage(1,2);
//	empStrings.forEach(System.out::println);
		
		
//		//user defined query by predefined keyword.
//		String response=empService.getEmployeeDetailsByName("priti");
//	    System.out.println(response);
	
		//finding employee greater than salary userdefined query using @Query+
//		List<String> responseList=empService.getEmployeesGreaterSalaryThan(2.0);
//		System.out.println(responseList);
		
		//dbspecific userdefinedquery
//		List<String> response2=empService.getallEmployyebyUserDefinedQuery();
//		System.out.println(response2);
			
	}

}
