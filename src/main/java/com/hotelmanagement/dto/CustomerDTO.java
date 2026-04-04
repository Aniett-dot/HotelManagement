package com.hotelmanagement.dto;

import com.hotelmanagement.entity.Customer;

import java.time.LocalDate;

public class CustomerDTO {
    private Integer custId;
    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
    private String email;
    private String phone;
    private String city;

    public CustomerDTO(){}

    public CustomerDTO(Integer custId, String firstName, String lastName,
                       LocalDate dateOfBirth, String email, String phone, String city) {
        this.custId = custId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.dateOfBirth = dateOfBirth;
        this.email = email;
        this.phone= phone;
        this.city = city;
    }
    public static CustomerDTO fromEntity(Customer c){
        return new CustomerDTO(c.getCustId(), c.getFirstName(), c.getLastName(), c.getDateOfBirth(),
                 c.getEmail(), c.getPhone(), c.getCity());
    }
    public Customer toEntity(){
    return new Customer(custId, firstName, lastName,dateOfBirth, email, phone, city);
    }

    public Integer getCustId() {
        return custId;
    }

    public void setCustId(Integer custId) {
        this.custId = custId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }
}
