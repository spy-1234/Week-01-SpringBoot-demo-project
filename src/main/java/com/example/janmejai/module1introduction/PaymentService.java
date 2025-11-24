package com.example.janmejai.module1introduction;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class PaymentService {

    public void pay(){
        System.out.println("Paying...");
    }

//    @PostConstruct
//    public void afterinit(){
//        System.out.println("Before paying");
//    }
//
//    @PreDestroy
//    public void beforedestroy(){
//        System.out.println("After Payment");
//    }
}
