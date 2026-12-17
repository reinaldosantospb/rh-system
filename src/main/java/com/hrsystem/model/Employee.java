package com.hrsystem.model;

import java.math.BigDecimal;

public class Employee implements Payable {
    // Attributes
    private Long id;
    private String name;
    private String email;
    private BigDecimal baseSalary;

    // Static attribute to generate unique IDs for each employee
    private static Long nextId = 1L;

    // Getters and setters - id
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
       if ( name == null || name.isBlank()) {
        throw new IllegalArgumentException("Name cannot be null or blank");
       }
        this.name = name;
    }

    // Getters and setters - email
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || email.isBlank()) {
        throw new IllegalArgumentException(
            "Email cannot be null or blank."
        );
    }
        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")){
            throw new IllegalArgumentException("Invalid email format");
        }
        this.email = email;
    }

    // Getters and setters - baseSalary
    public BigDecimal getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(BigDecimal baseSalary) {

        if (baseSalary == null || baseSalary.compareTo(BigDecimal.ZERO) < 0){
            throw new IllegalArgumentException("Salary cannot be negative or null.");
        }

        this.baseSalary = baseSalary;
    }

    // Constructors
    public Employee() {
        this.id = nextId++;

    }

    public Employee(String name, String email, BigDecimal baseSalary) {
        this();

        setName(name);
        setEmail(email);
        setBaseSalary(baseSalary);
    }

    @Override
    public BigDecimal calculateAmount() {
        return baseSalary;
    }

}
