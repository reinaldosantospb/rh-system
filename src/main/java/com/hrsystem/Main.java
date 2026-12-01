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

        System.out.println("ID 1: " + employee1.getId());
        System.out.println("ID 2: " + employee2.getId());
        System.out.println("Nome: " + employee2.getName());

    }
}