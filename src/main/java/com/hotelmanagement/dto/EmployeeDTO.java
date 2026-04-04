package com.hotelmanagement.dto;

import com.hotelmanagement.entity.Employee;

import java.time.LocalDate;

public class EmployeeDTO {
    private Integer empId;
    private String firstName;
    private String lastName;
    private LocalDate birthDate;
    private String email;
    private String title;
    private Double monthlySalary;

    public EmployeeDTO() {}

    public EmployeeDTO(Integer empId, String firstName, String lastName, LocalDate birthDate, String email,
                       String title, Double monthlySalary) {
        this.empId = empId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthDate = birthDate;
        this.email = email;
        this.title = title;
        this.monthlySalary = monthlySalary;
    }

    public static EmployeeDTO fromEntity(Employee e) {
        return new EmployeeDTO(e.getEmpId(), e.getFirstName(), e.getLastName(), e.getBirthDate(), e.getEmail(),
                               e.getTitle(), e.getMonthlySalary());
    }

    public Employee toEntity() {
        return new Employee(empId, firstName, lastName, birthDate, email, title, monthlySalary);
    }

    public Integer getEmpId() {
        return empId;
    }

    public void setEmpId(Integer empId) {
        this.empId = empId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Double getMonthlySalary() {
        return monthlySalary;
    }

    public void setMonthlySalary(Double monthlySalary) {
        this.monthlySalary = monthlySalary;
    }
}
