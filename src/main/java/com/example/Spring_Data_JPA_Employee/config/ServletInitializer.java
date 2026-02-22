package com.example.Spring_Data_JPA_Employee.config;

import com.example.Spring_Data_JPA_Employee.SpringDataJpaEmployeeApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

public class ServletInitializer extends SpringBootServletInitializer {

	@Override
	protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
		return application.sources(SpringDataJpaEmployeeApplication.class);
	}

}
