package com.subh.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import com.subh.bean.Student;

//@Component
public class DemoNetworkCheck implements ApplicationRunner {
	@Autowired
    private  Student student;
	@Override
	public void run(ApplicationArguments args) throws Exception {
		System.out.println("logic to check network connection");
//		System.out.println(student);

	}

}
