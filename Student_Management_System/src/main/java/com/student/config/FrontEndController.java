package com.student.config;

import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

public class FrontEndController extends AbstractAnnotationConfigDispatcherServletInitializer
{

	@Override
	protected Class<?>[] getRootConfigClasses() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	protected Class<?>[] getServletConfigClasses() {
		Class [] aboutconfigClasses= {StudentConfig.class}; 
		return aboutconfigClasses;
	}

	@Override
	protected String[] getServletMappings() {
		String mapping[]={"/"};
		return mapping;
	}

}