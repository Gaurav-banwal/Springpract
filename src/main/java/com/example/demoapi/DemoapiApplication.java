package com.example.demoapi;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
public class DemoapiApplication implements CommandLineRunner {


//    @Autowired
//    NotificationService notificationService;
    //unpreffered way before

//did final here so even bychnace we dont change it
//  final   NotificationService notificationService;

    @Autowired
    Map<String,NotificationService> notificationServiceMap = new HashMap<>();

//    public DemoapiApplication( NotificationService notificationService){
//         this.notificationService = notificationService;//Constructor Dependency injection , preffered
//    }

    public static void main(String[] args) {
        SpringApplication.run(DemoapiApplication.class, args);

    }


    @Override
    public void run(String... args) throws Exception {


        for(var notificationService : notificationServiceMap.entrySet() ){

            System.out.println(notificationService.getKey());
            notificationService.getValue().send("helllo");
        }


    }
}

