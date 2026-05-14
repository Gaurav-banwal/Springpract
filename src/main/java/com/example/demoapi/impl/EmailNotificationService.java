package com.example.demoapi.impl;

import com.example.demoapi.NotificationService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

//@Primary
@Component
@Qualifier("Emailnotif")
//@ConditionalOnProperty(name = "notification.type",havingValue = "email")
public class EmailNotificationService implements NotificationService {
    @Override
    public void send(String message) {

        System.out.println("sending email "+message);
    }
}
