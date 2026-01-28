package com.backendapplication.backendapplication.Entites;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.annotation.Generated;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;

@Entity
public class InsuranceEntity {
    
    @Id
    @GeneratedValue(strategy =GenerationType.IDENTITY)
    private long id;
    @NotBlank(message = "Please Enter a valid police Number")
    @Column(nullable = false)
    private  String policeNumber;
    
    @NotBlank(message = "Please Enter a valid insuranceType")
    @Column(nullable = false)
    private String insuranceType;
    @Column(nullable = false)
    private BigDecimal premiumAmt;
    @Column(nullable = false)
    private BigDecimal coverageAmt;
    @Column(nullable = false)
    private LocalDate startDate;
    @Column(nullable = false)
    private LocalDate endDate;
    
    @NotBlank(message = "Please Enter a valid status")
    @Column(nullable = false)
    private String status;

    
    @JsonBackReference
    @ManyToOne()
    @JoinColumn(name = "customer_id")
    private CustomerEntity customerEntity;

    public CustomerEntity getCustomerEntity() {
        return customerEntity;
    }
    public void setCustomerEntity(CustomerEntity customerEntity) {
        this.customerEntity = customerEntity;
    }
    public InsuranceEntity() {
    }
    public InsuranceEntity(String policeNumber, String insuranceType, BigDecimal premiumAmt, BigDecimal coverageAmt,
            LocalDate startDate, LocalDate endDate, String status) {
        this.policeNumber = policeNumber;
        this.insuranceType = insuranceType;
        this.premiumAmt = premiumAmt;
        this.coverageAmt = coverageAmt;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
    }
    public InsuranceEntity(long id, String policeNumber, String insuranceType, BigDecimal premiumAmt,
            BigDecimal coverageAmt, LocalDate startDate, LocalDate endDate, String status) {
        this.id = id;
        this.policeNumber = policeNumber;
        this.insuranceType = insuranceType;
        this.premiumAmt = premiumAmt;
        this.coverageAmt = coverageAmt;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
    }
     public long getId() {
        return id;
    }
    public String getPoliceNumber() {
        return policeNumber;
    }
    public void setPoliceNumber(String policeNumber) {
        this.policeNumber = policeNumber;
    }
    public String getInsuranceType() {
        return insuranceType;
    }
    public void setInsuranceType(String insuranceType) {
        this.insuranceType = insuranceType;
    }
    public BigDecimal getPremiumAmt() {
        return premiumAmt;
    }
    public void setPremiumAmt(BigDecimal premiumAmt) {
        this.premiumAmt = premiumAmt;
    }
    public BigDecimal getCoverageAmt() {
        return coverageAmt;
    }
    public void setCoverageAmt(BigDecimal coverageAmt) {
        this.coverageAmt = coverageAmt;
    }
    public LocalDate getstartDate() {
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
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }

}
