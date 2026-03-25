package com.Springboot_project;

import com.Spring.home;

/**
 * Hello world!
 *
 */
@springbootApplication
public class App 
{
    public static void main( String[] args )
    {
   
        System.out.println( "Hello World!" );
  
        home obj=new home();
        obj.name();
    }
}
