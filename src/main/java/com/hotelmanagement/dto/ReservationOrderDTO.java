package com.hotelmanagement.dto;

import com.hotelmanagement.entity.Customer;
import com.hotelmanagement.entity.Payment;
import com.hotelmanagement.entity.ReservationOrder;

import java.time.LocalDate;

public class ReservationOrderDTO {

    private Integer resOrderId;


    private Integer customerId;


    private Long paymentId;

    private LocalDate orderDate;

    public ReservationOrderDTO() {}

    public ReservationOrderDTO(Integer resOrderId, Integer customerId, Long paymentId, LocalDate orderDate) {
        this.resOrderId = resOrderId;
        this.customerId = customerId;
        this.paymentId = paymentId;
        this.orderDate = orderDate;
    }

    public static ReservationOrderDTO fromEntity(ReservationOrder ro) {
        if (ro == null) return null;


        Integer cId = (ro.getCustomer() != null) ? ro.getCustomer().getCustId() : null;
        Long pId = (ro.getPayment() != null) ? ro.getPayment().getPaymentId() : null;

        return new ReservationOrderDTO(ro.getResOrderId(), cId, pId, ro.getOrderDate());
    }

    public ReservationOrder toEntity() {
        ReservationOrder ro = new ReservationOrder();
        ro.setResOrderId(this.resOrderId);
        ro.setOrderDate(this.orderDate);

        if (this.customerId != null) {
            Customer c = new Customer();

            c.setCustId(this.customerId);
            ro.setCustomer(c);
        }
        if (this.paymentId != null) {
            Payment p = new Payment();

            p.setPaymentId(this.paymentId);
            ro.setPayment(p);
        }
        return ro;
    }


    public Integer getResOrderId() { return resOrderId; }
    public void setResOrderId(Integer resOrderId) { this.resOrderId = resOrderId; }

    public Integer getCustomerId() { return customerId; }
    public void setCustomerId(Integer customerId) { this.customerId = customerId; }

    public Long getPaymentId() { return paymentId; }
    public void setPaymentId(Long paymentId) { this.paymentId = paymentId; }

    public LocalDate getOrderDate() { return orderDate; }
    public void setOrderDate(LocalDate orderDate) { this.orderDate = orderDate; }
}