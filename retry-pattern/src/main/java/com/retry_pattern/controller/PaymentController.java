package com.retry_pattern.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.retry_pattern.service.*;

@RestController
@RequestMapping("/api")
public class PaymentController {
	 	    	
	private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @GetMapping("/payment")
    public String payment() {
        return paymentService.processPayment();
    }
    
    @GetMapping("/paymentWithRetryTemplate")
    public String paymentWithRetryTemplate() {
        return paymentService.payment();
    }

}
