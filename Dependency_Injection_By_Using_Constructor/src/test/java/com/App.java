package com;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.model.Car;

public class App
{
	public static void main(String[] args) {
		ApplicationContext context=new ClassPathXmlApplicationContext("com/files/CarConfig.xml");
		Car car=context.getBean(Car.class);
		System.out.println(car);
		
	}
}
