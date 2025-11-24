package com.payment.service;

import com.payment.entity.Payment;

import java.util.List;

public interface PaymentService {
    public Payment createPayment(Payment payment, String email);

    public Payment getPaymentByEmail(String email);

  public List<Payment> getAllPayment();
}
