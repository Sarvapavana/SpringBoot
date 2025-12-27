package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Payment;
import com.examly.springapp.service.PaymentService;


@RestController
@RequestMapping("/api/payments")
public class PaymentController {
    
    @Autowired
    PaymentService paymentService;

    @PostMapping
    public ResponseEntity<Payment> createPayment(@RequestBody Payment payment){
        Payment savedObject=paymentService.addPayment(payment);
        return new ResponseEntity<>(savedObject, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Payment>> getAllPayment(){
        List<Payment> pay=paymentService.getAllPayments();
        return new ResponseEntity<>(pay, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Payment> getPaymentById(@PathVariable Long paymentId){
        Payment payments=paymentService.getPaymentById(paymentId);
        return new ResponseEntity<> (payments, HttpStatus.OK);
    }
    
}
