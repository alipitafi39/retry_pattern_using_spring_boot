package com.retry_pattern.service;

import org.springframework.retry.annotation.Recover;
import org.springframework.retry.annotation.Retryable;
import org.springframework.retry.support.RetryTemplate;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.retry.annotation.Backoff;
import org.springframework.stereotype.Service;

import com.retry_pattern.exception.PaymentException;

@Service
public class PaymentService {

    @Autowired
    RetryTemplate retryTemplate;
    
    private int count = 0;

    // You may set hardcode maxAttempts or delay or get from application.properties
    // Here i have mentioned both 
    @Retryable(
            // retryFor = PaymentException.class,                  // Your custom class exception
    		// OR
    		retryFor = {                                           //  Retry Specific Exceptions
    			        Exception.class,
    			        RuntimeException.class
    		},
    		noRetryFor = {                                         // No Retry on such a exception
    			IllegalArgumentException.class	
    		},   
    		
    		// maxAttempts = 3,                                    // hard coded
    		// OR
    		maxAttemptsExpression = "${retry.maxAttempts}",        // configurable
    		
    		// backoff = @Backoff(delay = 10000, multiplier = 2)   // hard coded and multiplier used for multiply data every seconds
            // OR
            backoff = @Backoff(delayExpression = "${retry.delay}") // configurable
    )
    public String processPayment() {

        count++;

        System.out.println("Attempt : " + count);
        
        System.out.println("Scehduler "+ count +" start: " + LocalDateTime.now());

        //throw new PaymentException("Payment Gateway Down");
        // OR
        throw new RuntimeException("Payment Gateway Down");
    }

    @Recover
    public String recover(PaymentException ex) {

        System.out.println("Recover Method Called");

        return "Payment Service Currently Unavailable";
    }
    


    public String payment() {

        return retryTemplate.execute(context -> {        	
        	System.out.println("Scehduler "+context.getRetryCount()+ " start: " + LocalDateTime.now());
            System.out.println("Retry: " + context.getRetryCount());
            throw new RuntimeException("Failed");

        }, context -> {

            return "Recovered";

        });
    }

}

