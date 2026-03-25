package com.entity;

import java.util.Map;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class InsertEmployeeDetails {
//	private static EntityManager entryManager;
//	private static Object employeeDetails;

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		EmployeeDetails employeeDetails=new EmployeeDetails();
		System.out.println("Enter employee ID");
		int id=sc.nextInt();
		employeeDetails.setId(id);
		System.out.println("Enter employee Name");
		String name=sc.next();
		employeeDetails.setName(name);
		System.out.println("Enter employee salary");
		double salary=sc.nextDouble();
		employeeDetails.setSalary(salary);
		System.out.println("Enter employee DeptNo");
		int deptNo=sc.nextInt();
		employeeDetails.setDeptno(deptNo);
		
		//load the persistance.xml file
	    EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("Employee_management_System");
	    System.out.println("persistance.xml file is loaded");
	    
	    //establishing the connection
	    //creating the platform
	    
	    //establish the connection 
	    //creating the platform
	    EntityManager entityManager=entityManagerFactory.createEntityManager();
	    System.out.println("connect established");
	    
		EntityTransaction transaction=entityManager.getTransaction();
		//4)begin the connection
		transaction.begin();
		//5) performing the operations
		//insertion
		//updation
		//deletion
		//selection
		
		
	
		//persist() is used to specify the insertion operation
		entityManager.persist(employeeDetails);
		System.out.println("Employee Data Inserted");
		
		//6)committing the transaction
		transaction.commit();
		
	    
	    
//	    Map<String, Object> properties=entityManager.getProperties();
//	    System.out.println(properties);
	}

}
