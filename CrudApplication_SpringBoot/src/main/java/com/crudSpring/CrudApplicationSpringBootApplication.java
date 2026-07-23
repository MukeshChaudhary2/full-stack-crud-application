package com.crudSpring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@SpringBootApplication
public class CrudApplicationSpringBootApplication {

	public static void main(String[] args) {
		SpringApplication.run(CrudApplicationSpringBootApplication.class, args);
	}

}
