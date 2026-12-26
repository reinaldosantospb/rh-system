package com.hrsystem.service;

import com.hrsystem.model.Payable;

import java.math.BigDecimal;

public class PayrollManagement {

    public void processPayment(Payable payment){
        BigDecimal amount = payment.calculateAmount();
        System.out.println("Payment processed for amount: " + amount);
    }
}
