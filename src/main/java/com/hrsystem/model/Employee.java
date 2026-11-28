package com.hrsystem.model;

import java.math.BigDecimal;

public class Employee {
    private Long id;
    private String name;
    private String email;
    private BigDecimal baseSalary;

// Getters and setters - id
    public Long getId() {
        return id;
    }
    public void setId(Long id){
        this.id = id;
    }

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
        this.baseSalary = baseSalary;
    }
   
}
