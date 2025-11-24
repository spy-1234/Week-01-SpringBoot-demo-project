package com.example.janmejai.module1introduction;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
public class Module1introductionApplication implements CommandLineRunner {

    //dependency injection
    //PaymentService paymentServiceObj;
//    final NotificationService notificationServiceObj; //immutable for contructor dependency inj
//
//    public Module1introductionApplication(NotificationService notificationServiceObj) {
//        this.notificationServiceObj = notificationServiceObj;  // contructor dependency -- preferred way
//    }
    @Autowired
    Map<String, NotificationService> notificationServiceMap = new HashMap<>();

    public static void main(String[] args) {
		SpringApplication.run(Module1introductionApplication.class, args);

        //PaymentService paymentServiceObj = null;
        //paymentServiceObj.pay();
	}

    @Override
    public void run(String... args) throws Exception {
        //paymentServiceObj.pay();
        //NotificationService notificationServiceObj = new EmailNotificationService();
        //notificationServiceObj.send("hello");

        for (var notificationService : notificationServiceMap.entrySet()){
            System.out.println(notificationService.getKey());
            notificationService.getValue().send("Hello");
        }
    }
}
