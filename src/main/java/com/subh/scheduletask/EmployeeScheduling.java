package com.subh.scheduletask;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.subh.repository.EmployeeRepository;
import com.subh.service.EmployeeService;

@Service
public class EmployeeScheduling {
	@Autowired
	private EmployeeRepository empro;
	
	@Autowired
	private EmployeeService empService;
	
//	@Scheduled(cron = "*/5 * * * * *")
	public void totalNoOfEmployeeAgain() {
		String data=empService.getNoOfEmployeesService();
		System.out.println(data);
	}
	

}
