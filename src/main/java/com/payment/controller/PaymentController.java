package com.payment.controller;


import com.payment.entity.Payment;
import com.payment.service.PaymentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payment")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping
    public Payment createPayment(@RequestBody Payment payment, @PathVariable String email){
        return paymentService.createPayment(payment, email);
    }

    @GetMapping
    public List<Payment> getAllPayment(){
        return paymentService.getAllPayment();
    }

    @GetMapping("/{email}")
    public Payment getPaymentByEmail(@PathVariable String email){
        return paymentService.getPaymentByEmail(email);
    }

    @GetMapping("/test")
    public String Test(){
        return "Payment service is running ...";
    }
}
