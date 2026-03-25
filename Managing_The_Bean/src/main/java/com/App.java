package com;


import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.model.Customer;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context=new ClassPathXmlApplicationContext("com/files/CustomerConfig.xml");
        Customer customer1=context.getBean(Customer.class);
        customer1.setId(1);
        customer1.setName("lohith");
        customer1.setEmailid("lohith@gmail.com");
        customer1.customerDetails();
    }
}
