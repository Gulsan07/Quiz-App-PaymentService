package com.payment.service.impl;

import com.payment.entity.Payment;
import com.payment.repository.PaymentRepository;
import com.payment.service.PaymentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentServiceImpl implements PaymentService {

    PaymentRepository paymentRepository;

    public PaymentServiceImpl(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    @Override
    public Payment createPayment(Payment payment, String email) {

        System.out.println("hello");
        //call payment API
        return paymentRepository.save(payment);
    }

    @Override
    public Payment getPaymentByEmail(String email) {
        return paymentRepository.findByEmail(email);
    }

    @Override
    public List<Payment> getAllPayment() {
        return paymentRepository.findAll();
    }


}
