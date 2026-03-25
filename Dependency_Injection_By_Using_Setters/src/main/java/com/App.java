package com;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.model.Address;
import com.model.UserInformation;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context=new ClassPathXmlApplicationContext("com/files/UserConfig.xml");
       UserInformation userinformation=context.getBean(UserInformation.class);
        System.out.println(userinformation);
        System.out.println("User Id: " +userinformation.getUserId());
        System.out.println("User Name: "+userinformation.getName());
        System.out.println("User Number: "+userinformation.getMobileNumber());
        System.out.println("User Pin: "+userinformation.getAddress().getPin());
        System.out.println("User city: "+userinformation.getAddress().getCity());
        System.out.println("User State: "+userinformation.getAddress().getState());
        
        
//        Address address=context.getBean(Address.class);
//        System.out.println(address);
        
    }
}
