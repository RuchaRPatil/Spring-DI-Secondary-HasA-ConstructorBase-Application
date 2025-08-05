package com.cjc.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.cjc.model.Student;

public class Test
{
	public static void main(String[] args) 
	{
		ApplicationContext ap = new ClassPathXmlApplicationContext("bean.xml"); 
		Student stu= ap.getBean(Student.class);
		System.out.println("Rollno :"+stu.getRollno());
		System.out.println("Name :"+stu.getName());
		System.out.println("Pincode :"+stu.getAdr().getPincode());
		System.out.println("Areaname :"+stu.getAdr().getAreaname());
		System.out.println("Cityname :"+stu.getAdr().getCityname());
		
	}

}
