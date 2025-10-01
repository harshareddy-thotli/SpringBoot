package com.jfs;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@EnableAspectJAutoProxy
public class RevSpringBootApplication {

	public static void main(String[] args) {
		SpringApplication.run(RevSpringBootApplication.class, args);
	}

}
