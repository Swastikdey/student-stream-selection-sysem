package com.swastik.StreamSelectionSystem.service;

import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    public boolean processPayment(Double amount) {

        System.out.println("Payment Successful : ₹" + amount);

        return true;
    }
}