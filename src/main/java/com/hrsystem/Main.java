package com.hrsystem;

import java.math.BigDecimal;
import com.hrsystem.model.Employee;
import com.hrsystem.model.Invoice;
import com.hrsystem.model.Payable;
import com.hrsystem.service.PayrollManagement;
import com.hrsystem.model.ServicePayment;

public class Main {

    public static void main(String[] args) {

        PayrollManagement payrollManagement = new PayrollManagement();

        ServicePayment servicePayment = new ServicePayment(
            new BigDecimal("500.00")
        );

        // Create an Envoice 1
        Invoice invoice = new Invoice();
        // Set the amount for the invoice
        invoice.setAmount(new BigDecimal("250.00"));
        //Use Payable reference
        Payable invoicePayable = invoice;

        // Employee 1
        Employee employee1 = new Employee();

        // Employee 2
        Employee employee2 = new Employee(
                "João Silva",
                "joaosilva@hotmail.com",
                new BigDecimal("1500.00"));

        // Employee 3
        try {
            Employee employee3 = new Employee(
                    "Carlos",
                    "carlos@gmail",
                    new BigDecimal("1500.00"));

        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao cadastrar funcionário: " + e.getMessage());
        }

        // Employee Polymorphism
        Employee payable = employee2;
        System.out.println("Amount to be paid: " + payable.calculateAmount());

        System.out.println("ID 1: " + employee1.getId());
        System.out.println();
        System.out.println("ID 2: " + employee2.getId());
        System.out.println("Name: " + employee2.getName());
        System.out.println("Email: " + employee2.getEmail());
        System.out.println("Salary: " + employee2.getBaseSalary());
        System.out.println();

        // Calculate amount for invoice
        System.out.println("Invoice ID: " + invoice.getId());
        System.out.println("Invoice amount: " + invoicePayable.calculateAmount());

        payrollManagement.processPayment(employee2);
        payrollManagement.processPayment(invoice);
        payrollManagement.processPayment(servicePayment);

    }
}