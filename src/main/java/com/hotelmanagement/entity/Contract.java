package com.hotelmanagement.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "contracts")
public class Contract {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "contract_id")
    private Integer contractId;
    @OneToOne
    @JoinColumn(name = "empid")
    private Employee employee;
    @Column(name = "start_date")
    private LocalDate startDate;
    @Column(name = "end_date")
    private LocalDate endDate;
    @Column(name = "employment_type")
    private String employmentType;

    public Contract() {}

    public Contract(Integer contractId, Employee employee, LocalDate startDate, LocalDate endDate, String employmentType) {
        this.contractId = contractId;
        this.employee = employee;
        this.startDate = startDate;
        this.endDate = endDate;
        this.employmentType = employmentType;
    }

    public Integer getContractId() {
        return contractId;
    }

    public Employee getEmployee() {
        return employee;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public String getEmploymentType() {
        return employmentType;
    }
}
