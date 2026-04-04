package com.hotelmanagement.dto;

import com.hotelmanagement.entity.Contract;
import com.hotelmanagement.entity.Employee;

import java.time.LocalDate;

public class ContractDTO {
    private Integer contractId;
    private Integer empId;
    private LocalDate startDate;
    private LocalDate endDate;
    private String employmentType;

    public ContractDTO() {}

    public ContractDTO(Integer contractId, Integer empId, LocalDate startDate, LocalDate endDate, String employmentType) {
        this.contractId = contractId;
        this.empId = empId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.employmentType = employmentType;
    }

    public static ContractDTO fromEntity(Contract c) {
        return new ContractDTO(c.getContractId(), c.getEmployee().getEmpId(), c.getStartDate(), c.getEndDate(),
                c.getEmploymentType());
    }

    public Contract toEntity() {
        return new Contract(contractId, new Employee(empId, null, null, null, null,
                null, null), startDate, endDate, employmentType);
    }

    public Integer getContractId() {
        return contractId;
    }

    public void setContractId(Integer contractId) {
        this.contractId = contractId;
    }

    public Integer getEmpId() {
        return empId;
    }

    public void setEmpId(Integer empId) {
        this.empId = empId;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public String getEmploymentType() {
        return employmentType;
    }

    public void setEmploymentType(String employmentType) {
        this.employmentType = employmentType;
    }
}
