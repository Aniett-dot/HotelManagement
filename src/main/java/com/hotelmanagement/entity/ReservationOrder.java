package com.hotelmanagement.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "reservation_orders")
public class ReservationOrder {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "res_order_id")
    private Integer resOrderId;
    @ManyToOne
    @JoinColumn(name = "cust_id")
    private Customer customer;
    @OneToOne
    @JoinColumn(name = "payment_id")
    private Payment payment;
    @Column(name = "order_date")
    private LocalDate orderDate;

    public ReservationOrder() {}

    public ReservationOrder(Integer resOrderId, Customer customer, Payment payment, LocalDate orderDate) {
        this.resOrderId = resOrderId;
        this.customer = customer;
        this.payment = payment;
        this.orderDate = orderDate;
    }

    public Integer getResOrderId() {
        return resOrderId;
    }

    public void setResOrderId(Integer resOrderId) {
        this.resOrderId = resOrderId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Payment getPayment() {
        return payment;
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDate orderDate) {
        this.orderDate = orderDate;
    }
}
