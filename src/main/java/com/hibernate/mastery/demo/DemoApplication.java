package com.hibernate.mastery.demo;

import com.hibernate.mastery.demo.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * CommandLineRunner is very important
 */
@SpringBootApplication
public class DemoApplication implements CommandLineRunner {

    @Autowired
    private AccountService accountService;

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

    @Override
    public void run(String... args) {
        accountService.createAccount();
    }


}
