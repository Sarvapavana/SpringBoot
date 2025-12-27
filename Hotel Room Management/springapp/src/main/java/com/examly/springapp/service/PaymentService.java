package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.Payment;

public interface PaymentService {

    public Payment addPayment(Payment payment);
    public List<Payment> getAllPayments();
    public Payment getPaymentById(Long paymentId);
}
