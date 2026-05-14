package com.example.demoapi;


import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

//@Component
public class PaymentService {


    public void pay(){
        System.out.println("paying..");
    }

    @PostConstruct
    public void cond(){
        System.out.println("going to pay");
    }

     @PreDestroy
    public void dest(){
        System.out.println("payment done ");
     }


}
