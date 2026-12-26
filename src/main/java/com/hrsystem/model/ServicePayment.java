package com.hrsystem.model;
import java.math.BigDecimal;


public class ServicePayment implements Payable{

    private BigDecimal amount;

    public ServicePayment(BigDecimal amount) {
        this.amount = amount;
    }

    @Override
    public BigDecimal calculateAmount() {
        return amount;
    }

}
