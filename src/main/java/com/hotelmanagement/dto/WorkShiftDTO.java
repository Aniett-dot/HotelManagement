package com.hotelmanagement.dto;

import com.hotelmanagement.entity.Employee;
import com.hotelmanagement.entity.WorkShift;

import java.time.LocalDateTime;

public class WorkShiftDTO {
    private Integer shiftId;
    private Integer empId;
    private LocalDateTime startDate;
    private LocalDateTime endDate;

    public WorkShiftDTO() {}

    public WorkShiftDTO(Integer shiftId, Integer empId, LocalDateTime startDate, LocalDateTime endDate) {
        this.shiftId = shiftId;
        this.empId = empId;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public static WorkShiftDTO fromEntity(WorkShift ws) {
        return new WorkShiftDTO(ws.getShiftId(), ws.getEmployee().getEmpId(), ws.getStartDate(), ws.getEndDate());
    }

    public WorkShift toEntity() {
        return new WorkShift(shiftId,new Employee(empId, null, null, null, null,
                null, null), startDate, endDate);
    }

    public Integer getShiftId() {
        return shiftId;
    }

    public void setShiftId(Integer shiftId) {
        this.shiftId = shiftId;
    }

    public Integer getEmpId() {
        return empId;
    }

    public void setEmpId(Integer empId) {
        this.empId = empId;
    }

    public LocalDateTime getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDateTime startDate) {
        this.startDate = startDate;
    }

    public LocalDateTime getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDateTime endDate) {
        this.endDate = endDate;
    }
}
