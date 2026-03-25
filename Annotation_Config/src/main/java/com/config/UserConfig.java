package com.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.model.Address;
import com.model.UserDetails;
@Configuration
public class UserConfig {
	@Bean(name="userdetails")
	public UserDetails userDetailsBean()
	{
		UserDetails userDetails=new UserDetails();
		userDetails.setUserId(100);
		userDetails.setName("lohith");
		userDetails.setEmailId("lohithillumalla24@gmail.com");
		userDetails.setAddress(Address.addressDetailsBean());
		return userDetails;
		
	}
//	@Bean
//	public Address addressDetailsBean()
//	{
//		Address address=new Address();
//		address.setPin(532218);
//		address.setCity("palasa");
//		address.setState("Andhra Pradesh");
//		
//		return address;
//	} 

}
