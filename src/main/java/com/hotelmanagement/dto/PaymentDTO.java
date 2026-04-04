package com.hotelmanagement.dto;

import com.hotelmanagement.entity.Customer;
import com.hotelmanagement.entity.Payment;

public class PaymentDTO {
    private Long paymentId;
    private Double amount;
    private String paymentMethod;
    private Integer customerId;

    public PaymentDTO(){}
    public PaymentDTO(Long paymentId, Double amount, String paymentMethod, Integer customerId) {
        this.paymentId = paymentId;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.customerId = customerId;
    }
    public static PaymentDTO fromPayment(Payment p){
        return new PaymentDTO(p.getPaymentId(),p.getAmount(),p.getPaymentMethod(),p.getCustomer().getCustId());
    }
    public Payment toEntity(){
        return new Payment(paymentId,amount,paymentMethod,new Customer(customerId,null,null,null,
                null,null,null));
    }
    public Long getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(Long paymentId) {
        this.paymentId = paymentId;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public Integer getCustomerId() {
        return customerId;
    }

    public void setCustomer(Integer customerId) {
        this.customerId = customerId;
    }
}
