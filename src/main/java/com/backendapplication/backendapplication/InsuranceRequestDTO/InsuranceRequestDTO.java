package com.backendapplication.backendapplication.InsuranceRequestDTO;


import java.math.BigDecimal;
import java.time.LocalDate;

public class InsuranceRequestDTO {

    private String insuranceType;
    private String policeNumber;
    private BigDecimal premiumAmt;
    private BigDecimal coverageAmt;
    private LocalDate startDate;
    private LocalDate endDate;
    private String status;
    public String getInsuranceType() {
        return insuranceType;
    }
    public void setInsuranceType(String insuranceType) {
        this.insuranceType = insuranceType;
    }
    public String getPoliceNumber() {
        return policeNumber;
    }
    public void setPoliceNumber(String policeNumber) {
        this.policeNumber = policeNumber;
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
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
 

    // getters & setters
}

