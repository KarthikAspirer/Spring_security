package com.spring.springSecurity;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication

public class SpringSecurityApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringSecurityApplication.class, args);
        Logger logger = LoggerFactory.getLogger(SpringSecurityApplication.class);
        logger.info("Application running on PORT 8080");
	}

}
