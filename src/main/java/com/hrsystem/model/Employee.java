package com.hrsystem.model;

import java.math.BigDecimal;

public class Employee {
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

    /**
     * public void setId(Long id){
     * this.id = id;
     * }
     */

    // Getters and setters - name

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Getters and setters - email
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // Getters and setters - baseSalary
    public BigDecimal getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(BigDecimal baseSalary) {

        if (baseSalary == null || baseSalary.compareTo(BigDecimal.ZERO)< 0){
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

        this.name = name;
        this.email = email;
        setBaseSalary(baseSalary);
    }

}
