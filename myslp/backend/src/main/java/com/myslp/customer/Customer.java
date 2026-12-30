package com.myslp.customer;

import com.myslp.auth.Account;
import com.myslp.auth.Role;
import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "customer")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false)
    private String address;

    @Column(nullable = false)
    private String postcode;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PropertyType propertyType;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal credit;

    @OneToOne(optional = false)
    @JoinColumn(name = "account_id", unique = true)
    private Account account;

    protected Customer() {}

    public Customer(String fullName, String address, String postcode, PropertyType propertyType, Account account) {
        this.fullName = fullName;
        this.address = address;
        this.postcode = postcode;
        this.propertyType = propertyType;
        this.account = account;
        //Every new user will start with £500 credit in their account upon sign up
        this.credit = new BigDecimal("500.00");
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setPostcode(String postcode) {
        this.postcode = postcode;
    }

    public void setPropertyType(PropertyType propertyType) {
        this.propertyType = propertyType;
    }

    public void setCredit(BigDecimal credit) {
        this.credit = credit;
    }

    public void setAccount(Account account) {
        this.account = account;
    }
}
