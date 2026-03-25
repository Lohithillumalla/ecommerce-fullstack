package com.Dependency_Inject_By_Using_Annotation;

import org.springframework.context.ApplicationContext;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.model.StudentDetails;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	  ApplicationContext context=new ClassPathXmlApplicationContext("com/files/studentConfig.xml");
          StudentDetails studentDetails=context.getBean(StudentDetails.class);
//          System.out.println(studentDetails);
          studentDetails.studentRegistrationDetails();
    }
}
