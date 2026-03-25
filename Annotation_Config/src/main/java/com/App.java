package com;

import java.applet.AppletContext;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotatedBeanDefinitionReader;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.config.UserConfig;
import com.model.Address;
import com.model.UserDetails;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	ApplicationContext context=new AnnotationConfigApplicationContext(UserConfig.class);
    	String[] strings=context.getBeanDefinitionNames();
    	for(String s:strings)
    	{
    		System.out.println(s);
    	}
    	UserDetails userDetails=context.getBean(UserDetails.class);
    	System.out.println(userDetails);
    	
    }
}
