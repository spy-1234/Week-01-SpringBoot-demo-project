package com.example.janmejai.module1introduction;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Module1introductionApplication implements CommandLineRunner {

    @Autowired
    //dependency injection
    PaymentService paymentServiceObj;
	public static void main(String[] args) {
		SpringApplication.run(Module1introductionApplication.class, args);

        //PaymentService paymentServiceObj = null;
        //paymentServiceObj.pay();
	}

    @Override
    public void run(String... args) throws Exception {
        paymentServiceObj.pay();
    }
}
