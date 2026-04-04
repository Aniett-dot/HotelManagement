package com.hotelmanagement.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "employees")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "emp_id")
    private Integer empId;
    @Column(name = "first_name")
    private String firstName;
    @Column(name = "last_name")
    private String lastName;
    @Column(name = "birth_date")
    private LocalDate birthDate;
    @Column(name = "email")
    private String email;
    @Column(name = "title")
    private String title;
    @Column(name = "monthly_salary")
    private Double monthlySalary;

    public Employee() {}

    public Employee(Integer empId, String firstName, String lastName, LocalDate birthDate, String email,
                    String title, Double monthlySalary) {
        this.empId = empId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthDate = birthDate;
        this.email = email;
        this.title = title;
        this.monthlySalary = monthlySalary;
    }

    public Integer getEmpId() {
        return empId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public String getEmail() {
        return email;
    }

    public String getTitle() {
        return title;
    }

    public Double getMonthlySalary() {
        return monthlySalary;
    }
}
