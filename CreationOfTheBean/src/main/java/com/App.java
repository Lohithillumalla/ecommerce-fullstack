package com;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.model.Employee;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context=new ClassPathXmlApplicationContext("com/files/sample.xml");
        
//        ApplicationContext student=new ClassPathXmlApplicationContext("com/files/sample.xml");
        
        
//        Employee emp=(Employee)context.getBean("emp");
//        emp.employeeDetails();
        
//        Employee emp=context.getBean(Employee.class);
//        emp.employeeDetails();
        
        Employee emp=context.getBean("emp",Employee.class);
        emp.employeeDetails();
  }
}
