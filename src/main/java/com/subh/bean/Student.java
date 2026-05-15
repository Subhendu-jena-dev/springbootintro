package com.subh.bean;

import java.util.Map;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Component
@Lazy
@ConfigurationProperties(prefix = "subh.student")
@Getter
@Setter
@ToString
public class Student {
	 int id;
     String name;
     Map<String, Integer> marks;
     
     {
    	 System.out.println("Student object created");
     }
     

}
