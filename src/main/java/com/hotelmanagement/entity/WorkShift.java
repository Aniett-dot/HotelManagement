package com.hotelmanagement.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "work_shifts")
public class WorkShift {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "shift_id")
    private Integer shiftId;
    @ManyToOne
    @JoinColumn(name = "emp_id")
    private Employee employee;
    @Column(name = "start_date")
    private LocalDateTime startDate;
    @Column(name = "end_date")
    private LocalDateTime endDate;

    public WorkShift() {}

    public WorkShift(Integer shiftId, Employee empId, LocalDateTime startDate, LocalDateTime endDate) {
        this.shiftId = shiftId;
        this.employee = empId;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public Integer getShiftId() {
        return shiftId;
    }

    public Employee getEmployee() {
        return employee;
    }

    public LocalDateTime getStartDate() {
        return startDate;
    }

    public LocalDateTime getEndDate() {
        return endDate;
    }
}
