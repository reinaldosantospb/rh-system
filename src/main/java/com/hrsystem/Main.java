package com.hrsystem;

import java.math.BigDecimal;
import com.hrsystem.model.Employee;

public class Main {

    public static void main(String[] args) {

        Employee employee1 = new Employee();
        
        Employee employee2 = new Employee(
                "João",
                "joao@email.com",
                new BigDecimal("1500.00"));
        try {
            Employee employee3 = new Employee(
                    "Carlos",
                    "carlos@email.com",
                    new BigDecimal("-500.00"));

        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao cadastrar funcionário: " + e.getMessage());
        }

        System.out.println("ID 1: " + employee1.getId());
        System.out.println();
        System.out.println("ID 2: " + employee2.getId());
        System.out.println("Name: " + employee2.getName());
        System.out.println("Email: " + employee2.getEmail());
        System.out.println("Salary: " + employee2.getBaseSalary());
        System.out.println();
              
        
    }
}